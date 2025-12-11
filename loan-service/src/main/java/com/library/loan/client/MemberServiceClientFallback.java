package com.library.loan.client;

import com.library.loan.dto.MemberDTO;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Fallback implementation for Member Service client
 */
@Component
public class MemberServiceClientFallback implements MemberServiceClient {

    @Override
    public MemberDTO getMemberById(Long id) {
        return MemberDTO.builder()
                .id(id)
                .firstName("Member")
                .lastName("Service Unavailable")
                .email("N/A")
                .build();
    }

    @Override
    public Map<String, Boolean> canMemberBorrow(Long id) {
        return Map.of("canBorrow", false);
    }

    @Override
    public void incrementBorrowCount(Long id) {
        throw new RuntimeException("Member Service is unavailable");
    }

    @Override
    public void decrementBorrowCount(Long id) {
        throw new RuntimeException("Member Service is unavailable");
    }
}

