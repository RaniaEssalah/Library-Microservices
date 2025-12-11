package com.library.member.repository;

import com.library.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByEmail(String email);

    List<Member> findByActiveTrue();

    List<Member> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);

    @Query("SELECT m FROM Member m WHERE m.currentBorrowCount < m.maxBorrowLimit AND m.active = true")
    List<Member> findMembersEligibleToBorrow();

    @Modifying
    @Query("UPDATE Member m SET m.currentBorrowCount = m.currentBorrowCount + 1 WHERE m.id = :memberId AND m.currentBorrowCount < m.maxBorrowLimit AND m.active = true")
    int incrementBorrowCount(@Param("memberId") Long memberId);

    @Modifying
    @Query("UPDATE Member m SET m.currentBorrowCount = m.currentBorrowCount - 1 WHERE m.id = :memberId AND m.currentBorrowCount > 0")
    int decrementBorrowCount(@Param("memberId") Long memberId);
}

