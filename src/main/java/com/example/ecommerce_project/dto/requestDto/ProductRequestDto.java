package com.example.ecommerce_project.dto.requestDto;

import com.example.ecommerce_project.entity.Merchant;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Getter
@Size
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDto {

    @NotNull(message = "Product name cannot be null")
    private String productName;

    @Size(max =1000, message = "Description cannot be null")
    private String description;

    @NotNull(message = "Image cannot be null")
    private String image;

    @NotNull(message = "Stock cannot be null")
    private Long stock;

    @NotNull(message = "Price cannot be null")
    private BigDecimal price;

    @NotNull(message = "Merchant ID cannot be null")
    private Long merchantId;

}
