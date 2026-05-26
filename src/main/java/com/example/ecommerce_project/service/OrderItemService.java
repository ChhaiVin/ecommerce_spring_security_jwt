package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.responseDto.OrderItemResponseDto;

import java.util.List;

public interface OrderItemService {
    List<OrderItemResponseDto> getAllOrderItems();

    List<OrderItemResponseDto> getOrderItemsByOrderId(Long orderId);

    List<OrderItemResponseDto> getOrderItemsByProductId(Long productId);
}
