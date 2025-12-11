package com.library.book.mapper;

import com.library.book.dto.BookDTO;
import com.library.book.dto.CreateBookRequest;
import com.library.book.entity.Author;
import com.library.book.entity.Book;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-04T01:10:38+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 19.0.2 (Amazon.com Inc.)"
)
@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public BookDTO toDTO(Book book) {
        if ( book == null ) {
            return null;
        }

        BookDTO.BookDTOBuilder bookDTO = BookDTO.builder();

        bookDTO.authorId( bookAuthorId( book ) );
        bookDTO.id( book.getId() );
        bookDTO.title( book.getTitle() );
        bookDTO.isbn( book.getIsbn() );
        bookDTO.description( book.getDescription() );
        bookDTO.publishedDate( book.getPublishedDate() );
        bookDTO.availableCopies( book.getAvailableCopies() );
        bookDTO.totalCopies( book.getTotalCopies() );

        bookDTO.authorName( book.getAuthor() != null ? book.getAuthor().getFirstName() + " " + book.getAuthor().getLastName() : null );

        return bookDTO.build();
    }

    @Override
    public Book toEntity(CreateBookRequest request) {
        if ( request == null ) {
            return null;
        }

        Book.BookBuilder book = Book.builder();

        book.availableCopies( request.getTotalCopies() );
        book.title( request.getTitle() );
        book.isbn( request.getIsbn() );
        book.description( request.getDescription() );
        book.publishedDate( request.getPublishedDate() );
        book.totalCopies( request.getTotalCopies() );

        return book.build();
    }

    @Override
    public List<BookDTO> toDTOList(List<Book> books) {
        if ( books == null ) {
            return null;
        }

        List<BookDTO> list = new ArrayList<BookDTO>( books.size() );
        for ( Book book : books ) {
            list.add( toDTO( book ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDTO(BookDTO dto, Book entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
        if ( dto.getIsbn() != null ) {
            entity.setIsbn( dto.getIsbn() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getPublishedDate() != null ) {
            entity.setPublishedDate( dto.getPublishedDate() );
        }
        if ( dto.getAvailableCopies() != null ) {
            entity.setAvailableCopies( dto.getAvailableCopies() );
        }
        if ( dto.getTotalCopies() != null ) {
            entity.setTotalCopies( dto.getTotalCopies() );
        }
    }

    private Long bookAuthorId(Book book) {
        if ( book == null ) {
            return null;
        }
        Author author = book.getAuthor();
        if ( author == null ) {
            return null;
        }
        Long id = author.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
