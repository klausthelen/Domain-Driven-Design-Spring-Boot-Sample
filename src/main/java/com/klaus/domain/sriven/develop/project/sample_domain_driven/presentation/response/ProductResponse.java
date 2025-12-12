package com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.response;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.ProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductResponse {
    
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private String currency;
    private int stockQuantity;
    private ProductStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public ProductResponse() {
    }
    
    public static ProductResponse fromDTO(ProductDTO dto) {
        ProductResponse response = new ProductResponse();
        response.id = dto.getId();
        response.name = dto.getName();
        response.description = dto.getDescription();
        response.price = dto.getPrice();
        response.currency = dto.getCurrency();
        response.stockQuantity = dto.getStockQuantity();
        response.status = dto.getStatus();
        response.createdAt = dto.getCreatedAt();
        response.updatedAt = dto.getUpdatedAt();
        return response;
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
