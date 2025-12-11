package com.library.auth.dto;

import com.library.auth.entity.Role;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;
    private String tokenType;
    private Long expiresIn;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Set<Role> roles;
}

