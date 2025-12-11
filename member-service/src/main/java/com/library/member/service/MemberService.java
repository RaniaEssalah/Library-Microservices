package com.library.member.service;

import com.library.member.dto.CreateMemberRequest;
import com.library.member.dto.MemberDTO;
import com.library.member.entity.Member;
import com.library.member.exception.MemberNotEligibleException;
import com.library.member.exception.ResourceNotFoundException;
import com.library.member.mapper.MemberMapper;
import com.library.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    @Transactional(readOnly = true)
    public List<MemberDTO> getAllMembers() {
        return memberMapper.toDTOList(memberRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<MemberDTO> getActiveMembers() {
        return memberMapper.toDTOList(memberRepository.findByActiveTrue());
    }

    @Transactional(readOnly = true)
    public MemberDTO getMemberById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", id));
        return memberMapper.toDTO(member);
    }

    @Transactional(readOnly = true)
    public MemberDTO getMemberByEmail(String email) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with email: " + email));
        return memberMapper.toDTO(member);
    }

    public MemberDTO createMember(CreateMemberRequest request) {
        Member member = memberMapper.toEntity(request);
        Member savedMember = memberRepository.save(member);
        return memberMapper.toDTO(savedMember);
    }

    public MemberDTO updateMember(Long id, MemberDTO memberDTO) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", id));
        memberMapper.updateEntityFromDTO(memberDTO, member);
        Member updatedMember = memberRepository.save(member);
        return memberMapper.toDTO(updatedMember);
    }

    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Member", id);
        }
        memberRepository.deleteById(id);
    }

    public void deactivateMember(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", id));
        member.setActive(false);
        memberRepository.save(member);
    }

    public void activateMember(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", id));
        member.setActive(true);
        memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public List<MemberDTO> searchMembers(String name) {
        return memberMapper.toDTOList(
                memberRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name));
    }

    @Transactional(readOnly = true)
    public boolean canMemberBorrow(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member", memberId));
        return member.getActive() && member.getCurrentBorrowCount() < member.getMaxBorrowLimit();
    }

    public void incrementBorrowCount(Long memberId) {
        int updated = memberRepository.incrementBorrowCount(memberId);
        if (updated == 0) {
            throw new MemberNotEligibleException(memberId);
        }
    }

    public void decrementBorrowCount(Long memberId) {
        int updated = memberRepository.decrementBorrowCount(memberId);
        if (updated == 0) {
            throw new ResourceNotFoundException("Member", memberId);
        }
    }
}

