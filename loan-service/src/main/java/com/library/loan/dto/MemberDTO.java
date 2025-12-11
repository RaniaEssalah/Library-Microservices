package com.library.loan.dto;

import lombok.*;

import java.time.LocalDate;

/**
 * DTO for Member data received from Member Service
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private LocalDate membershipDate;
    private Boolean active;
    private Integer maxBorrowLimit;
    private Integer currentBorrowCount;
}

