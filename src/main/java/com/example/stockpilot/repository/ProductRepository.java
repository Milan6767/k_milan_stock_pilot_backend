package com.example.stockpilot.repository;

import com.example.stockpilot.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findBySupplierId(Long supplierId);

    List<Product> findByStockQuantityLessThanEqual(Integer threshold);

    long countByStockQuantity(Integer stockQuantity);

    @Query("""
            SELECT COALESCE(SUM(p.stockQuantity * p.unitPrice), 0)
            FROM Product p
            """)
    BigDecimal getTotalStockValue();
}