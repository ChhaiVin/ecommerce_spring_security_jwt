package com.example.ecommerce_project.dto.requestDto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemRequestDto {
    private Long productId; // ID របស់ផលិតផលនីមួយៗ

    private Long quantity;
}
