package com.library.book.service;

import com.library.book.dto.BookDTO;
import com.library.book.dto.CreateBookRequest;
import com.library.book.entity.Author;
import com.library.book.entity.Book;
import com.library.book.exception.BookNotAvailableException;
import com.library.book.exception.ResourceNotFoundException;
import com.library.book.mapper.BookMapper;
import com.library.book.repository.AuthorRepository;
import com.library.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    @Transactional(readOnly = true)
    public List<BookDTO> getAllBooks() {
        return bookMapper.toDTOList(bookRepository.findAll());
    }

    @Transactional(readOnly = true)
    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
        return bookMapper.toDTO(book);
    }

    @Transactional(readOnly = true)
    public BookDTO getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ISBN: " + isbn));
        return bookMapper.toDTO(book);
    }

    public BookDTO createBook(CreateBookRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author", request.getAuthorId()));

        Book book = bookMapper.toEntity(request);
        book.setAuthor(author);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toDTO(savedBook);
    }

    public BookDTO updateBook(Long id, BookDTO bookDTO) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
        bookMapper.updateEntityFromDTO(bookDTO, book);

        if (bookDTO.getAuthorId() != null && !bookDTO.getAuthorId().equals(book.getAuthor().getId())) {
            Author author = authorRepository.findById(bookDTO.getAuthorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Author", bookDTO.getAuthorId()));
            book.setAuthor(author);
        }

        Book updatedBook = bookRepository.save(book);
        return bookMapper.toDTO(updatedBook);
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book", id);
        }
        bookRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<BookDTO> searchBooks(String title) {
        return bookMapper.toDTOList(bookRepository.findByTitleContainingIgnoreCase(title));
    }

    @Transactional(readOnly = true)
    public List<BookDTO> getAvailableBooks() {
        return bookMapper.toDTOList(bookRepository.findByAvailableCopiesGreaterThan(0));
    }

    @Transactional(readOnly = true)
    public List<BookDTO> getBooksByAuthor(Long authorId) {
        return bookMapper.toDTOList(bookRepository.findByAuthorId(authorId));
    }

    @Transactional(readOnly = true)
    public boolean isBookAvailable(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", bookId));
        return book.getAvailableCopies() > 0;
    }

    public void borrowBook(Long bookId) {
        int updated = bookRepository.decrementAvailableCopies(bookId);
        if (updated == 0) {
            throw new BookNotAvailableException(bookId);
        }
    }

    public void returnBook(Long bookId) {
        int updated = bookRepository.incrementAvailableCopies(bookId);
        if (updated == 0) {
            throw new ResourceNotFoundException("Book", bookId);
        }
    }
}

