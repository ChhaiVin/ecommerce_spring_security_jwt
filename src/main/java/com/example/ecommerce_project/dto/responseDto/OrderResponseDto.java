package com.example.ecommerce_project.dto.responseDto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
public class OrderResponseDto {
    private Long orderId;

    private LocalDateTime orderDate;

    private String status;

    private BigDecimal totalAmount;

    private Long userId;

    private List<OrderItemResponseDto> orderItems;
}
