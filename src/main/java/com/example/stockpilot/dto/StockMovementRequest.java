package com.example.stockpilot.dto;

import com.example.stockpilot.entity.StockMovementType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record StockMovementRequest(
        @NotNull Long productId,
        @NotNull StockMovementType type,
        @NotNull @Min(1) Integer quantity,
        String reason
) {
}