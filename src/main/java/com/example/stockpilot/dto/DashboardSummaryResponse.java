package com.example.stockpilot.dto;

import java.math.BigDecimal;

public record DashboardSummaryResponse(
        long totalProducts,
        BigDecimal totalStockValue,
        long lowStockProducts,
        long outOfStockProducts
) {
}