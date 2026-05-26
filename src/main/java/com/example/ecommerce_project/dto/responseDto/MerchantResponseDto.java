package com.example.ecommerce_project.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MerchantResponseDto {

    private Long id;

    private String merchantName;

    private Long userId;

    private Long countryCode;
}
