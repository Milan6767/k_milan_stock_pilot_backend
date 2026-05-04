package com.example.stockpilot.service;

import com.example.stockpilot.dto.ChartDataResponse;
import com.example.stockpilot.dto.DashboardSummaryResponse;
import com.example.stockpilot.entity.Product;
import com.example.stockpilot.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ProductRepository productRepository;

    public DashboardSummaryResponse getSummary() {
        List<Product> products = productRepository.findAll();

        long lowStockProducts = products.stream()
                .filter(p -> p.getStockQuantity() <= p.getMinimumStockLevel())
                .count();

        long outOfStockProducts = products.stream()
                .filter(p -> p.getStockQuantity() == 0)
                .count();

        return new DashboardSummaryResponse(
                products.size(),
                productRepository.getTotalStockValue(),
                lowStockProducts,
                outOfStockProducts
        );
    }

    public List<ChartDataResponse> getStockValueByCategory() {
        return productRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        p -> p.getCategory() != null ? p.getCategory().getName() : "Uncategorized",
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                this::stockValue,
                                BigDecimal::add
                        )
                ))
                .entrySet()
                .stream()
                .map(e -> new ChartDataResponse(e.getKey(), e.getValue()))
                .toList();
    }

    public List<ChartDataResponse> getStockValueBySupplier() {
        return productRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        p -> p.getSupplier() != null ? p.getSupplier().getName() : "No supplier",
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                this::stockValue,
                                BigDecimal::add
                        )
                ))
                .entrySet()
                .stream()
                .map(e -> new ChartDataResponse(e.getKey(), e.getValue()))
                .toList();
    }

    public List<ChartDataResponse> getTopProductsByValue() {
        return productRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(this::stockValue).reversed())
                .limit(10)
                .map(p -> new ChartDataResponse(p.getName(), stockValue(p)))
                .toList();
    }

    private BigDecimal stockValue(Product product) {
        return product.getUnitPrice()
                .multiply(BigDecimal.valueOf(product.getStockQuantity()));
    }
}