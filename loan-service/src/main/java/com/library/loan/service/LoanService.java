package com.library.loan.service;

import com.library.loan.client.BookServiceClient;
import com.library.loan.client.MemberServiceClient;
import com.library.loan.dto.*;
import com.library.loan.entity.Loan;
import com.library.loan.entity.LoanStatus;
import com.library.loan.exception.LoanNotAllowedException;
import com.library.loan.exception.ResourceNotFoundException;
import com.library.loan.mapper.LoanMapper;
import com.library.loan.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class LoanService {

    private final LoanRepository loanRepository;
    private final LoanMapper loanMapper;
    private final BookServiceClient bookServiceClient;
    private final MemberServiceClient memberServiceClient;

    private static final int DEFAULT_LOAN_PERIOD_DAYS = 14;

    @Transactional(readOnly = true)
    public List<LoanDTO> getAllLoans() {
        return loanRepository.findAll().stream()
                .map(this::enrichLoanDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public LoanDTO getLoanById(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", id));
        return enrichLoanDTO(loan);
    }

    @Transactional(readOnly = true)
    public List<LoanDTO> getLoansByMember(Long memberId) {
        return loanRepository.findByMemberId(memberId).stream()
                .map(this::enrichLoanDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LoanDTO> getActiveLoansByMember(Long memberId) {
        return loanRepository.findByMemberIdAndStatus(memberId, LoanStatus.ACTIVE).stream()
                .map(this::enrichLoanDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LoanDTO> getOverdueLoans() {
        return loanRepository.findOverdueLoans(LocalDate.now()).stream()
                .map(this::enrichLoanDTO)
                .collect(Collectors.toList());
    }

    /**
     * Creates a new loan with synchronous communication to Book and Member services
     */
    public LoanDTO createLoan(CreateLoanRequest request) {
        log.info("Creating loan for book {} and member {}", request.getBookId(), request.getMemberId());

        // Step 1: Verify book exists and is available (Synchronous call to Book Service)
        BookDTO book = bookServiceClient.getBookById(request.getBookId());
        if (book == null || "N/A".equals(book.getIsbn())) {
            throw new ResourceNotFoundException("Book", request.getBookId());
        }

        Map<String, Boolean> bookAvailability = bookServiceClient.checkBookAvailability(request.getBookId());
        if (!Boolean.TRUE.equals(bookAvailability.get("available"))) {
            throw new LoanNotAllowedException("Book is not available for loan");
        }

        // Step 2: Verify member exists and can borrow (Synchronous call to Member Service)
        MemberDTO member = memberServiceClient.getMemberById(request.getMemberId());
        if (member == null || "N/A".equals(member.getEmail())) {
            throw new ResourceNotFoundException("Member", request.getMemberId());
        }

        Map<String, Boolean> memberEligibility = memberServiceClient.canMemberBorrow(request.getMemberId());
        if (!Boolean.TRUE.equals(memberEligibility.get("canBorrow"))) {
            throw new LoanNotAllowedException("Member is not eligible to borrow books");
        }

        // Step 3: Create the loan
        int loanPeriod = request.getLoanPeriodDays() != null ? request.getLoanPeriodDays() : DEFAULT_LOAN_PERIOD_DAYS;
        
        Loan loan = Loan.builder()
                .bookId(request.getBookId())
                .memberId(request.getMemberId())
                .loanDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(loanPeriod))
                .status(LoanStatus.ACTIVE)
                .notes(request.getNotes())
                .build();

        // Step 4: Update book availability (Synchronous call to Book Service)
        bookServiceClient.borrowBook(request.getBookId());
        log.info("Book {} marked as borrowed", request.getBookId());

        // Step 5: Update member borrow count (Synchronous call to Member Service)
        memberServiceClient.incrementBorrowCount(request.getMemberId());
        log.info("Member {} borrow count incremented", request.getMemberId());

        // Step 6: Save loan
        Loan savedLoan = loanRepository.save(loan);
        log.info("Loan created with id {}", savedLoan.getId());

        return loanMapper.toDTOWithDetails(savedLoan, book, member);
    }

    /**
     * Returns a book with synchronous communication to Book and Member services
     */
    public LoanDTO returnBook(Long loanId) {
        log.info("Processing return for loan {}", loanId);

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));

        if (loan.getStatus() != LoanStatus.ACTIVE && loan.getStatus() != LoanStatus.OVERDUE) {
            throw new LoanNotAllowedException("Loan is not active and cannot be returned");
        }

        // Update loan status
        loan.setReturnDate(LocalDate.now());
        loan.setStatus(LoanStatus.RETURNED);

        // Step 1: Update book availability (Synchronous call to Book Service)
        bookServiceClient.returnBook(loan.getBookId());
        log.info("Book {} marked as returned", loan.getBookId());

        // Step 2: Update member borrow count (Synchronous call to Member Service)
        memberServiceClient.decrementBorrowCount(loan.getMemberId());
        log.info("Member {} borrow count decremented", loan.getMemberId());

        // Step 3: Save updated loan
        Loan updatedLoan = loanRepository.save(loan);
        log.info("Loan {} marked as returned", loanId);

        return enrichLoanDTO(updatedLoan);
    }

    public LoanDTO extendLoan(Long loanId, int additionalDays) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));

        if (loan.getStatus() != LoanStatus.ACTIVE) {
            throw new LoanNotAllowedException("Only active loans can be extended");
        }

        loan.setDueDate(loan.getDueDate().plusDays(additionalDays));
        Loan updatedLoan = loanRepository.save(loan);
        
        return enrichLoanDTO(updatedLoan);
    }

    public void markOverdueLoans() {
        List<Loan> overdueLoans = loanRepository.findOverdueLoans(LocalDate.now());
        overdueLoans.forEach(loan -> {
            loan.setStatus(LoanStatus.OVERDUE);
            loanRepository.save(loan);
        });
        log.info("Marked {} loans as overdue", overdueLoans.size());
    }

    /**
     * Enriches loan DTO with book and member details from external services
     */
    private LoanDTO enrichLoanDTO(Loan loan) {
        BookDTO book = null;
        MemberDTO member = null;

        try {
            book = bookServiceClient.getBookById(loan.getBookId());
        } catch (Exception e) {
            log.warn("Unable to fetch book details for loan {}: {}", loan.getId(), e.getMessage());
        }

        try {
            member = memberServiceClient.getMemberById(loan.getMemberId());
        } catch (Exception e) {
            log.warn("Unable to fetch member details for loan {}: {}", loan.getId(), e.getMessage());
        }

        return loanMapper.toDTOWithDetails(loan, book, member);
    }
}

