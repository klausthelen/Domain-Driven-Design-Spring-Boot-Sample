package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.event;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;

import java.math.BigDecimal;

public class ProductCreatedEvent extends DomainEvent {
    
    private final ProductId productId;
    private final String name;
    private final BigDecimal price;
    private final String currency;
    
    public ProductCreatedEvent(ProductId productId, String name, BigDecimal price, String currency) {
        super();
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.currency = currency;
    }
    
    public ProductId getProductId() {
        return productId;
    }
    
    public String getName() {
        return name;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public String getCurrency() {
        return currency;
    }
}
