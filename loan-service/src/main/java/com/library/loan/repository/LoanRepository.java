package com.library.loan.repository;

import com.library.loan.entity.Loan;
import com.library.loan.entity.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByMemberId(Long memberId);

    List<Loan> findByBookId(Long bookId);

    List<Loan> findByStatus(LoanStatus status);

    List<Loan> findByMemberIdAndStatus(Long memberId, LoanStatus status);

    @Query("SELECT l FROM Loan l WHERE l.status = 'ACTIVE' AND l.dueDate < :today")
    List<Loan> findOverdueLoans(@Param("today") LocalDate today);

    Optional<Loan> findByBookIdAndMemberIdAndStatus(Long bookId, Long memberId, LoanStatus status);

    @Query("SELECT COUNT(l) FROM Loan l WHERE l.memberId = :memberId AND l.status = 'ACTIVE'")
    long countActiveLoansByMember(@Param("memberId") Long memberId);
}

