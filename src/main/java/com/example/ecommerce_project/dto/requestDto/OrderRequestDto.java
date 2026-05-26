package com.example.ecommerce_project.dto.requestDto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequestDto {
    private Long userId; //

    private List<OrderItemRequestDto> items;
}
