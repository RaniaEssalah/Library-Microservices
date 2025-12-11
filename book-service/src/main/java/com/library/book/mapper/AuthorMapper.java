package com.library.book.mapper;

import com.library.book.dto.AuthorDTO;
import com.library.book.entity.Author;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    @Mapping(target = "bookCount", expression = "java(author.getBooks() != null ? author.getBooks().size() : 0)")
    AuthorDTO toDTO(Author author);

    @Mapping(target = "books", ignore = true)
    @Mapping(target = "id", ignore = true)
    Author toEntity(AuthorDTO authorDTO);

    List<AuthorDTO> toDTOList(List<Author> authors);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "books", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(AuthorDTO dto, @MappingTarget Author entity);
}

