package com.example.ecommerce_project.service.impl;

import com.example.ecommerce_project.config.ImageConfig;
import com.example.ecommerce_project.dto.requestDto.ProductRequestDto;
import com.example.ecommerce_project.dto.responseDto.ProductResponseDto;
import com.example.ecommerce_project.entity.Merchant;
import com.example.ecommerce_project.entity.Product;
import com.example.ecommerce_project.repo.MerchantRepository;
import com.example.ecommerce_project.repo.ProductRepository;
import com.example.ecommerce_project.service.ProductServices;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductServices {

    //Dependency injection
    private final ProductRepository productRepository;
    private final MerchantRepository merchantRepository;
    private final ImageConfig imageConfig;
    public ProductServiceImpl(
            ProductRepository productRepository,
            MerchantRepository merchantRepository,
            ImageConfig imageConfig) {
        this.productRepository = productRepository;
        this.merchantRepository = merchantRepository;
        this.imageConfig = imageConfig;
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        Merchant merchant = merchantRepository.findById(productRequestDto.getMerchantId())
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + productRequestDto.getMerchantId()));

        Product product = new Product();
        product.setProductName(productRequestDto.getProductName());
        product.setDescription(productRequestDto.getDescription());
        product.setImage(productRequestDto.getImage());
        product.setStock(productRequestDto.getStock());
        product.setPrice(productRequestDto.getPrice());
        product.setMerchant(merchant);

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<Product> product = productRepository.findAll();
        return product.stream().map(this::mapToResponse).toList();
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow(
                () -> new RuntimeException("Product not found with id: " + productId));
        return mapToResponse(product);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        Merchant merchant = merchantRepository.findById(productRequestDto.getMerchantId())
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + productRequestDto.getMerchantId()));

        product.setProductName(productRequestDto.getProductName());
        product.setDescription(productRequestDto.getDescription());
        product.setStock(productRequestDto.getStock());
        product.setPrice(productRequestDto.getPrice());
        product.setMerchant(merchant);

        if (productRequestDto.getImage() != null &&
                !productRequestDto.getImage().isEmpty()) {

            product.setImage(productRequestDto.getImage());
        }

        Product updatedProduct = productRepository.save(product);

        return mapToResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        productRepository.delete(product);

    }

    @Override
    public ProductResponseDto mapToResponse(Product product) {
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setProductId(product.getProductId());
        productResponseDto.setProductName(product.getProductName());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setImage(product.getImage());
        productResponseDto.setStock(product.getStock());
        productResponseDto.setPrice(product.getPrice());
        if (product.getMerchant() != null) {
            productResponseDto.setMerchantId(product.getMerchant().getId());
        }
        return productResponseDto;
    }
}
