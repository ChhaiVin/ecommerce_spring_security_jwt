package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.requestDto.OrderRequestDto;
import com.example.ecommerce_project.dto.responseDto.OrderResponseDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
    List<OrderResponseDto> getAllOrders();
    OrderResponseDto getOrderById(Long orderId);
    OrderResponseDto updateOrder(Long orderId, String status);
}
