package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductDTO {
    
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private String currency;
    private int stockQuantity;
    private ProductStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public ProductDTO() {
    }
    
    public static ProductDTO fromDomain(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.id = product.getId().getValue();
        dto.name = product.getName();
        dto.description = product.getDescription();
        dto.price = product.getPrice().getAmount();
        dto.currency = product.getPrice().getCurrency();
        dto.stockQuantity = product.getStockQuantity();
        dto.status = product.getStatus();
        dto.createdAt = product.getCreatedAt();
        dto.updatedAt = product.getUpdatedAt();
        return dto;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    
    public int getStockQuantity() {
        return stockQuantity;
    }
    
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    public ProductStatus getStatus() {
        return status;
    }
    
    public void setStatus(ProductStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
