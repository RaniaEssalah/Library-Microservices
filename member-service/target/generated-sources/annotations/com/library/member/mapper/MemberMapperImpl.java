package com.library.member.mapper;

import com.library.member.dto.CreateMemberRequest;
import com.library.member.dto.MemberDTO;
import com.library.member.entity.Member;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-04T01:11:19+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 19.0.2 (Amazon.com Inc.)"
)
@Component
public class MemberMapperImpl implements MemberMapper {

    @Override
    public MemberDTO toDTO(Member member) {
        if ( member == null ) {
            return null;
        }

        MemberDTO.MemberDTOBuilder memberDTO = MemberDTO.builder();

        memberDTO.id( member.getId() );
        memberDTO.firstName( member.getFirstName() );
        memberDTO.lastName( member.getLastName() );
        memberDTO.email( member.getEmail() );
        memberDTO.phone( member.getPhone() );
        memberDTO.address( member.getAddress() );
        memberDTO.membershipDate( member.getMembershipDate() );
        memberDTO.active( member.getActive() );
        memberDTO.maxBorrowLimit( member.getMaxBorrowLimit() );
        memberDTO.currentBorrowCount( member.getCurrentBorrowCount() );

        return memberDTO.build();
    }

    @Override
    public Member toEntity(CreateMemberRequest request) {
        if ( request == null ) {
            return null;
        }

        Member.MemberBuilder member = Member.builder();

        member.firstName( request.getFirstName() );
        member.lastName( request.getLastName() );
        member.email( request.getEmail() );
        member.phone( request.getPhone() );
        member.address( request.getAddress() );

        member.membershipDate( LocalDate.now() );
        member.active( true );
        member.maxBorrowLimit( 5 );
        member.currentBorrowCount( 0 );

        return member.build();
    }

    @Override
    public List<MemberDTO> toDTOList(List<Member> members) {
        if ( members == null ) {
            return null;
        }

        List<MemberDTO> list = new ArrayList<MemberDTO>( members.size() );
        for ( Member member : members ) {
            list.add( toDTO( member ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDTO(MemberDTO dto, Member entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getFirstName() != null ) {
            entity.setFirstName( dto.getFirstName() );
        }
        if ( dto.getLastName() != null ) {
            entity.setLastName( dto.getLastName() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getPhone() != null ) {
            entity.setPhone( dto.getPhone() );
        }
        if ( dto.getAddress() != null ) {
            entity.setAddress( dto.getAddress() );
        }
        if ( dto.getActive() != null ) {
            entity.setActive( dto.getActive() );
        }
        if ( dto.getMaxBorrowLimit() != null ) {
            entity.setMaxBorrowLimit( dto.getMaxBorrowLimit() );
        }
        if ( dto.getCurrentBorrowCount() != null ) {
            entity.setCurrentBorrowCount( dto.getCurrentBorrowCount() );
        }
    }
}
