package com.example.ecommerce_project.repo;

import com.example.ecommerce_project.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
