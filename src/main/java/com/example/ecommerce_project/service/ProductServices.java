package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.requestDto.ProductRequestDto;
import com.example.ecommerce_project.dto.responseDto.ProductResponseDto;
import com.example.ecommerce_project.entity.Product;

import java.util.List;

public interface ProductServices {

    ProductResponseDto createProduct(ProductRequestDto productRequestDto);

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto getProductById(Long productId);

    ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto);

    void deleteProduct(Long productId);

    ProductResponseDto mapToResponse(Product product);
}
