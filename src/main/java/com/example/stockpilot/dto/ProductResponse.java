package com.example.stockpilot.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
        Long id,
        String name,
        String sku,
        String description,
        Long categoryId,
        String categoryName,
        Long supplierId,
        String supplierName,
        Integer stockQuantity,
        Integer minimumStockLevel,
        BigDecimal unitPrice,
        BigDecimal stockValue,
        boolean lowStock,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}