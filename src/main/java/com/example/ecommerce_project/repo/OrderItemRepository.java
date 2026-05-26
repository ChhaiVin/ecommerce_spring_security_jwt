package com.example.ecommerce_project.repo;

import com.example.ecommerce_project.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByIdOrderId(Long orderId);

    List<OrderItem> findByIdProductId(Long productId);
}
