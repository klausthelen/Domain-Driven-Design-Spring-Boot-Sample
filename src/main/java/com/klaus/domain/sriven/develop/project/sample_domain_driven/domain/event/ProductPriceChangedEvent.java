package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.event;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;

import java.math.BigDecimal;

public class ProductPriceChangedEvent extends DomainEvent {
    
    private final ProductId productId;
    private final BigDecimal oldPrice;
    private final BigDecimal newPrice;
    private final String currency;
    
    public ProductPriceChangedEvent(ProductId productId, BigDecimal oldPrice, 
                                   BigDecimal newPrice, String currency) {
        super();
        this.productId = productId;
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
        this.currency = currency;
    }
    
    public ProductId getProductId() {
        return productId;
    }
    
    public BigDecimal getOldPrice() {
        return oldPrice;
    }
    
    public BigDecimal getNewPrice() {
        return newPrice;
    }
    
    public String getCurrency() {
        return currency;
    }
}
