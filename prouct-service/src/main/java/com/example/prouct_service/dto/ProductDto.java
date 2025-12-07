package com.example.prouct_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductDto {

    @NotBlank(message = "product name is required")
    private String productName;

    @NotBlank(message = "description is required")
    private String description;

    @NotNull(message = "price is required")
    private Double price;

    @NotNull(message = "stock is required")
    private Integer stock;
}
