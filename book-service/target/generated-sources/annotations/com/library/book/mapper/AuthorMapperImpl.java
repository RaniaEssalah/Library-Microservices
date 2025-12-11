package com.library.book.mapper;

import com.library.book.dto.AuthorDTO;
import com.library.book.entity.Author;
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
public class AuthorMapperImpl implements AuthorMapper {

    @Override
    public AuthorDTO toDTO(Author author) {
        if ( author == null ) {
            return null;
        }

        AuthorDTO.AuthorDTOBuilder authorDTO = AuthorDTO.builder();

        authorDTO.id( author.getId() );
        authorDTO.firstName( author.getFirstName() );
        authorDTO.lastName( author.getLastName() );
        authorDTO.biography( author.getBiography() );

        authorDTO.bookCount( author.getBooks() != null ? author.getBooks().size() : 0 );

        return authorDTO.build();
    }

    @Override
    public Author toEntity(AuthorDTO authorDTO) {
        if ( authorDTO == null ) {
            return null;
        }

        Author.AuthorBuilder author = Author.builder();

        author.firstName( authorDTO.getFirstName() );
        author.lastName( authorDTO.getLastName() );
        author.biography( authorDTO.getBiography() );

        return author.build();
    }

    @Override
    public List<AuthorDTO> toDTOList(List<Author> authors) {
        if ( authors == null ) {
            return null;
        }

        List<AuthorDTO> list = new ArrayList<AuthorDTO>( authors.size() );
        for ( Author author : authors ) {
            list.add( toDTO( author ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDTO(AuthorDTO dto, Author entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getFirstName() != null ) {
            entity.setFirstName( dto.getFirstName() );
        }
        if ( dto.getLastName() != null ) {
            entity.setLastName( dto.getLastName() );
        }
        if ( dto.getBiography() != null ) {
            entity.setBiography( dto.getBiography() );
        }
    }
}
