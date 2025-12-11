package com.library.book.mapper;

import com.library.book.dto.BookDTO;
import com.library.book.dto.CreateBookRequest;
import com.library.book.entity.Book;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "authorId", source = "author.id")
    @Mapping(target = "authorName", expression = "java(book.getAuthor() != null ? book.getAuthor().getFirstName() + \" \" + book.getAuthor().getLastName() : null)")
    BookDTO toDTO(Book book);

    @Mapping(target = "author", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "availableCopies", source = "totalCopies")
    Book toEntity(CreateBookRequest request);

    List<BookDTO> toDTOList(List<Book> books);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(BookDTO dto, @MappingTarget Book entity);
}

