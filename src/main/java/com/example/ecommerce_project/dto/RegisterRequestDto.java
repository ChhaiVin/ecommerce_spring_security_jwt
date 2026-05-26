package com.example.ecommerce_project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDto {
    private String username;
    private String email;
    private String password;
    private String gender;
    private String role;

    @JsonProperty("country_code")
    private Long countriesCode;
}
