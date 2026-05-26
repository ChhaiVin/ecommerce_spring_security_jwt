package com.example.ecommerce_project.dto.responseDto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponseDto {
    private Long productId;

    private String productName; // ថែមឈ្មោះទំនិញដើម្បីឱ្យ Frontend ងាយស្រួលយកទៅបង្ហាញលើ UI

    private Long quantity;

    private BigDecimal price;
}
