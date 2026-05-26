package com.example.ecommerce_project.dto.responseDto;

import com.example.ecommerce_project.entity.Merchant;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {

    private Long productId;

    private String productName;

    private String description;

    private String image;

    private Long stock;

    private BigDecimal price;

    private Long merchantId;

}
