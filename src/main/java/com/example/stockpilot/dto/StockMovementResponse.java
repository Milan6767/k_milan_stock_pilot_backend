package com.example.stockpilot.dto;

import com.example.stockpilot.entity.StockMovementType;

import java.time.LocalDateTime;

public record StockMovementResponse(
        Long id,
        Long productId,
        String productName,
        StockMovementType type,
        Integer quantity,
        String reason,
        LocalDateTime createdAt
) {
}