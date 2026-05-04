package com.example.stockpilot.dto;

import java.math.BigDecimal;

public record ChartDataResponse(
        String label,
        BigDecimal value
) {
}