package com.example.ecommerce_project.dto.requestDto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {

    private String username;
    private String gender;
    private String email;
    private String password;
    private String role;       // ឧទាហរណ៍៖ "USER", "MERCHANT", "ADMIN"
    private Long countryCode;
}
