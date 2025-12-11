package com.library.loan.mapper;

import com.library.loan.dto.LoanDTO;
import com.library.loan.entity.Loan;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-04T01:12:12+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 19.0.2 (Amazon.com Inc.)"
)
@Component
public class LoanMapperImpl implements LoanMapper {

    @Override
    public LoanDTO toDTO(Loan loan) {
        if ( loan == null ) {
            return null;
        }

        LoanDTO.LoanDTOBuilder loanDTO = LoanDTO.builder();

        loanDTO.id( loan.getId() );
        loanDTO.bookId( loan.getBookId() );
        loanDTO.memberId( loan.getMemberId() );
        loanDTO.loanDate( loan.getLoanDate() );
        loanDTO.dueDate( loan.getDueDate() );
        loanDTO.returnDate( loan.getReturnDate() );
        loanDTO.status( loan.getStatus() );
        loanDTO.notes( loan.getNotes() );

        return loanDTO.build();
    }

    @Override
    public List<LoanDTO> toDTOList(List<Loan> loans) {
        if ( loans == null ) {
            return null;
        }

        List<LoanDTO> list = new ArrayList<LoanDTO>( loans.size() );
        for ( Loan loan : loans ) {
            list.add( toDTO( loan ) );
        }

        return list;
    }
}
