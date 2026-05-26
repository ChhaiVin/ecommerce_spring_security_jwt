package com.example.ecommerce_project.service.impl;

import com.example.ecommerce_project.dto.requestDto.OrderRequestDto;
import com.example.ecommerce_project.dto.responseDto.OrderItemResponseDto;
import com.example.ecommerce_project.dto.responseDto.OrderResponseDto;
import com.example.ecommerce_project.entity.*;
import com.example.ecommerce_project.repo.OrderRepository;
import com.example.ecommerce_project.repo.ProductRepository;
import com.example.ecommerce_project.repo.UserRepository;
import com.example.ecommerce_project.service.OrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
        User user = userRepository.findById(orderRequestDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + orderRequestDto.getUserId()));
        Order order = new Order();
        order.setUser(user);
        order.setStatus("Pending");
        order.setOrderDate(LocalDateTime.now());

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for(var item : orderRequestDto.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with id: " + item.getProductId()));

            BigDecimal total = product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            totalAmount = totalAmount.add(total);

            OrderItemId orderItemId = new OrderItemId();
            orderItemId.setProductId(product.getProductId());

            OrderItem orderItem = new OrderItem();
            orderItem.setId(orderItemId);
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItems.add(orderItem);
        }
        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    @Override
    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public OrderResponseDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return mapToResponse(order);
    }

    @Override
    public OrderResponseDto updateOrder(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        order.setStatus(status.toUpperCase()); // បំប្លែងជាអក្សរធំ (PENDING, COMPLETED, CANCELLED)
        return mapToResponse(orderRepository.save(order));
    }

    private OrderResponseDto mapToResponse(Order order) {
        if (order == null) return null;

        OrderResponseDto dto = new OrderResponseDto();
        dto.setOrderId(order.getOrderId());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setUserId(order.getUser().getId());


        if (order.getOrderItems() != null) {
            List<OrderItemResponseDto> itemDtos = order.getOrderItems().stream().map(item -> {
                OrderItemResponseDto itemDto = new OrderItemResponseDto();
                itemDto.setProductId(item.getProduct().getProductId());
                itemDto.setProductName(item.getProduct().getProductName()); // ទាញយកឈ្មោះពី Product Entity ចំៗ
                itemDto.setQuantity(item.getQuantity());
                itemDto.setPrice(item.getPrice());
                return itemDto;
            }).toList();

            dto.setOrderItems(itemDtos);
        }

        return dto;
    }
}

