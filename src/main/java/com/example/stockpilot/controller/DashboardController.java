package com.example.stockpilot.controller;

import com.example.stockpilot.dto.ChartDataResponse;
import com.example.stockpilot.dto.DashboardSummaryResponse;
import com.example.stockpilot.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryResponse getSummary() {
        return dashboardService.getSummary();
    }

    @GetMapping("/stock-value-by-category")
    public List<ChartDataResponse> getStockValueByCategory() {
        return dashboardService.getStockValueByCategory();
    }

    @GetMapping("/stock-value-by-supplier")
    public List<ChartDataResponse> getStockValueBySupplier() {
        return dashboardService.getStockValueBySupplier();
    }

    @GetMapping("/top-products-by-value")
    public List<ChartDataResponse> getTopProductsByValue() {
        return dashboardService.getTopProductsByValue();
    }
}