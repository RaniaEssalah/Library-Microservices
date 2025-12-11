package com.library.loan.client;

import com.library.loan.dto.MemberDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Map;

/**
 * Feign client for synchronous communication with Member Service
 */
@FeignClient(name = "member-service", fallback = MemberServiceClientFallback.class)
public interface MemberServiceClient {

    @GetMapping("/api/members/{id}")
    MemberDTO getMemberById(@PathVariable("id") Long id);

    @GetMapping("/api/members/{id}/can-borrow")
    Map<String, Boolean> canMemberBorrow(@PathVariable("id") Long id);

    @PostMapping("/api/members/{id}/borrow")
    void incrementBorrowCount(@PathVariable("id") Long id);

    @PostMapping("/api/members/{id}/return")
    void decrementBorrowCount(@PathVariable("id") Long id);
}

