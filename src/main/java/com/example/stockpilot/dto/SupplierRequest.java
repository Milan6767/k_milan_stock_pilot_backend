package com.example.stockpilot.dto;

import jakarta.validation.constraints.NotBlank;

public record SupplierRequest(
        @NotBlank String name,
        String email,
        String phone,
        String address
) {
}