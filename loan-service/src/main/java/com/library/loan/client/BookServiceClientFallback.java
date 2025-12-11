package com.library.loan.client;

import com.library.loan.dto.BookDTO;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Fallback implementation for Book Service client
 */
@Component
public class BookServiceClientFallback implements BookServiceClient {

    @Override
    public BookDTO getBookById(Long id) {
        return BookDTO.builder()
                .id(id)
                .title("Book Service Unavailable")
                .isbn("N/A")
                .build();
    }

    @Override
    public Map<String, Boolean> checkBookAvailability(Long id) {
        return Map.of("available", false);
    }

    @Override
    public void borrowBook(Long id) {
        throw new RuntimeException("Book Service is unavailable");
    }

    @Override
    public void returnBook(Long id) {
        throw new RuntimeException("Book Service is unavailable");
    }
}

