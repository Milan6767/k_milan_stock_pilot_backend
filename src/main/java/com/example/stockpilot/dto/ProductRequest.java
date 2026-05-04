package com.example.stockpilot.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank String name,
        @NotBlank String sku,
        String description,
        Long categoryId,
        Long supplierId,
        @NotNull @Min(0) Integer stockQuantity,
        @NotNull @Min(0) Integer minimumStockLevel,
        @NotNull @DecimalMin("0.0") BigDecimal unitPrice
) {
}