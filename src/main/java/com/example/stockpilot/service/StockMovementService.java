package com.example.stockpilot.service;

import com.example.stockpilot.dto.StockMovementRequest;
import com.example.stockpilot.dto.StockMovementResponse;
import com.example.stockpilot.entity.Product;
import com.example.stockpilot.entity.StockMovement;
import com.example.stockpilot.entity.StockMovementType;
import com.example.stockpilot.repository.ProductRepository;
import com.example.stockpilot.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductRepository productRepository;

    public List<StockMovementResponse> findAll() {
        return stockMovementRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public StockMovementResponse create(StockMovementRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new RuntimeException("Product not found: " + request.productId()));

        applyStockChange(product, request.type(), request.quantity());

        StockMovement movement = StockMovement.builder()
                .product(product)
                .type(request.type())
                .quantity(request.quantity())
                .reason(request.reason())
                .build();

        productRepository.save(product);
        StockMovement saved = stockMovementRepository.save(movement);

        return toResponse(saved);
    }

    private void applyStockChange(Product product, StockMovementType type, Integer quantity) {
        int currentStock = product.getStockQuantity();

        switch (type) {
            case IN -> product.setStockQuantity(currentStock + quantity);

            case OUT -> {
                if (currentStock < quantity) {
                    throw new RuntimeException("Not enough stock. Current stock: " + currentStock);
                }
                product.setStockQuantity(currentStock - quantity);
            }

            case ADJUSTMENT -> product.setStockQuantity(quantity);
        }
    }

    private StockMovementResponse toResponse(StockMovement movement) {
        return new StockMovementResponse(
                movement.getId(),
                movement.getProduct().getId(),
                movement.getProduct().getName(),
                movement.getType(),
                movement.getQuantity(),
                movement.getReason(),
                movement.getCreatedAt()
        );
    }
}