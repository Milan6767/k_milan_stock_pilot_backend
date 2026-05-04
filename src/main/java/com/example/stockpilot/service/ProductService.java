package com.example.stockpilot.service;

import com.example.stockpilot.dto.ProductRequest;
import com.example.stockpilot.dto.ProductResponse;
import com.example.stockpilot.entity.Category;
import com.example.stockpilot.entity.Product;
import com.example.stockpilot.entity.Supplier;
import com.example.stockpilot.repository.CategoryRepository;
import com.example.stockpilot.repository.ProductRepository;
import com.example.stockpilot.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductResponse findById(Long id) {
        Product product = getProduct(id);
        return toResponse(product);
    }

    public ProductResponse create(ProductRequest request) {
        Category category = getCategoryOrNull(request.categoryId());
        Supplier supplier = getSupplierOrNull(request.supplierId());

        Product product = Product.builder()
                .name(request.name())
                .sku(request.sku())
                .description(request.description())
                .category(category)
                .supplier(supplier)
                .stockQuantity(request.stockQuantity())
                .minimumStockLevel(request.minimumStockLevel())
                .unitPrice(request.unitPrice())
                .build();

        return toResponse(productRepository.save(product));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = getProduct(id);

        product.setName(request.name());
        product.setSku(request.sku());
        product.setDescription(request.description());
        product.setCategory(getCategoryOrNull(request.categoryId()));
        product.setSupplier(getSupplierOrNull(request.supplierId()));
        product.setStockQuantity(request.stockQuantity());
        product.setMinimumStockLevel(request.minimumStockLevel());
        product.setUnitPrice(request.unitPrice());

        return toResponse(productRepository.save(product));
    }

    public void delete(Long id) {
        Product product = getProduct(id);
        productRepository.delete(product);
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    private Category getCategoryOrNull(Long id) {
        if (id == null) return null;
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    private Supplier getSupplierOrNull(Long id) {
        if (id == null) return null;
        return supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
    }

    private ProductResponse toResponse(Product product) {
        BigDecimal stockValue = product.getUnitPrice()
                .multiply(BigDecimal.valueOf(product.getStockQuantity()));

        boolean lowStock = product.getStockQuantity() <= product.getMinimumStockLevel();

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getCategory() != null ? product.getCategory().getId() : null,
                product.getCategory() != null ? product.getCategory().getName() : null,
                product.getSupplier() != null ? product.getSupplier().getId() : null,
                product.getSupplier() != null ? product.getSupplier().getName() : null,
                product.getStockQuantity(),
                product.getMinimumStockLevel(),
                product.getUnitPrice(),
                stockValue,
                lowStock,
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}