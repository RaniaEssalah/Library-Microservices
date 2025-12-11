package com.library.loan.dto;

import lombok.*;

import java.time.LocalDate;

/**
 * DTO for Book data received from Book Service
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDTO {

    private Long id;
    private String title;
    private String isbn;
    private String description;
    private LocalDate publishedDate;
    private Integer availableCopies;
    private Integer totalCopies;
    private Long authorId;
    private String authorName;
}

