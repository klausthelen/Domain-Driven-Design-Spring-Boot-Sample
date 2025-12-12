package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto;

import java.math.BigDecimal;

public class CreateProductDTO {
    
    private String name;
    private String description;
    private BigDecimal price;
    private String currency;
    private int initialStock;
    
    public CreateProductDTO() {
    }
    
    public CreateProductDTO(String name, String description, BigDecimal price, 
                           String currency, int initialStock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.currency = currency;
        this.initialStock = initialStock;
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
    
    public int getInitialStock() {
        return initialStock;
    }
    
    public void setInitialStock(int initialStock) {
        this.initialStock = initialStock;
    }
}
