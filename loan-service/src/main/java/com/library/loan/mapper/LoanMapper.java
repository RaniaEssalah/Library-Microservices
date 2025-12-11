package com.library.loan.mapper;

import com.library.loan.dto.BookDTO;
import com.library.loan.dto.LoanDTO;
import com.library.loan.dto.MemberDTO;
import com.library.loan.entity.Loan;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(target = "bookTitle", ignore = true)
    @Mapping(target = "bookIsbn", ignore = true)
    @Mapping(target = "memberName", ignore = true)
    @Mapping(target = "memberEmail", ignore = true)
    LoanDTO toDTO(Loan loan);

    List<LoanDTO> toDTOList(List<Loan> loans);

    default LoanDTO toDTOWithDetails(Loan loan, BookDTO book, MemberDTO member) {
        LoanDTO dto = toDTO(loan);
        if (book != null) {
            dto.setBookTitle(book.getTitle());
            dto.setBookIsbn(book.getIsbn());
        }
        if (member != null) {
            dto.setMemberName(member.getFirstName() + " " + member.getLastName());
            dto.setMemberEmail(member.getEmail());
        }
        return dto;
    }
}

