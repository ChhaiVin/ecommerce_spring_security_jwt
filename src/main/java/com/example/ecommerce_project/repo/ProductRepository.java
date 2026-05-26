package com.example.ecommerce_project.repo;

import com.example.ecommerce_project.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
