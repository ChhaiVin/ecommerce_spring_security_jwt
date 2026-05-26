package com.example.ecommerce_project.service.impl;

import com.example.ecommerce_project.dto.responseDto.OrderItemResponseDto;
import com.example.ecommerce_project.entity.OrderItem;
import com.example.ecommerce_project.repo.OrderItemRepository;
import com.example.ecommerce_project.service.OrderItemService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemServiceImpl(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }


    @Override
    public List<OrderItemResponseDto> getAllOrderItems() {
        return orderItemRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<OrderItemResponseDto> getOrderItemsByOrderId(Long orderId) {
        return orderItemRepository.findByIdOrderId(orderId).stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<OrderItemResponseDto> getOrderItemsByProductId(Long productId) {
        return orderItemRepository.findByIdProductId(productId).stream().map(this::mapToResponse).toList();
    }

    private OrderItemResponseDto mapToResponse(OrderItem item) {
        OrderItemResponseDto dto = new OrderItemResponseDto();
        dto.setProductId(item.getProduct().getProductId());
        dto.setProductName(item.getProduct().getProductName());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        return dto;
    }
}
