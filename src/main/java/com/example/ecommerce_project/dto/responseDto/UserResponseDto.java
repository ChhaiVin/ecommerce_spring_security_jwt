package com.example.ecommerce_project.dto.responseDto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponseDto {
    private Long id;
    private String username;
    private String gender;
    private String email;
    private String role;
    private LocalDateTime createdAt;
    private Long countryCode;
}
