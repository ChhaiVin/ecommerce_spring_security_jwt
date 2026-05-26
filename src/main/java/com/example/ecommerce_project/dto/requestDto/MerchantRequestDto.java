package com.example.ecommerce_project.dto.requestDto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MerchantRequestDto {

    @NotNull(message = "Merchant name cannot be null")
    private String merchantName;

    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotNull(message = "Country code cannot be null")
    private Long countryCode;

}
