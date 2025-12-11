package com.library.member.exception;

public class MemberNotEligibleException extends RuntimeException {

    public MemberNotEligibleException(String message) {
        super(message);
    }

    public MemberNotEligibleException(Long memberId) {
        super(String.format("Member with id %d is not eligible to borrow books", memberId));
    }
}

