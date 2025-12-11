package com.library.loan.client;

import com.library.loan.dto.BookDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Map;

/**
 * Feign client for synchronous communication with Book Service
 */
@FeignClient(name = "book-service", fallback = BookServiceClientFallback.class)
public interface BookServiceClient {

    @GetMapping("/api/books/{id}")
    BookDTO getBookById(@PathVariable("id") Long id);

    @GetMapping("/api/books/{id}/available")
    Map<String, Boolean> checkBookAvailability(@PathVariable("id") Long id);

    @PostMapping("/api/books/{id}/borrow")
    void borrowBook(@PathVariable("id") Long id);

    @PostMapping("/api/books/{id}/return")
    void returnBook(@PathVariable("id") Long id);
}

