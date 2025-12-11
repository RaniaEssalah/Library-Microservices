package com.library.member.mapper;

import com.library.member.dto.CreateMemberRequest;
import com.library.member.dto.MemberDTO;
import com.library.member.entity.Member;
import org.mapstruct.*;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "spring", imports = {LocalDate.class})
public interface MemberMapper {

    MemberDTO toDTO(Member member);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "membershipDate", expression = "java(LocalDate.now())")
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "maxBorrowLimit", constant = "5")
    @Mapping(target = "currentBorrowCount", constant = "0")
    Member toEntity(CreateMemberRequest request);

    List<MemberDTO> toDTOList(List<Member> members);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "membershipDate", ignore = true)
    void updateEntityFromDTO(MemberDTO dto, @MappingTarget Member entity);
}

