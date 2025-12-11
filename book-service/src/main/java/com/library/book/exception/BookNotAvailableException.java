package com.library.book.exception;

public class BookNotAvailableException extends RuntimeException {

    public BookNotAvailableException(String message) {
        super(message);
    }

    public BookNotAvailableException(Long bookId) {
        super(String.format("Book with id %d is not available for loan", bookId));
    }
}

