package com.example.stockpilot.repository;

import com.example.stockpilot.entity.StockMovement;
import com.example.stockpilot.entity.StockMovementType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    List<StockMovement> findByProductId(Long productId);

    List<StockMovement> findByType(StockMovementType type);

    List<StockMovement> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}