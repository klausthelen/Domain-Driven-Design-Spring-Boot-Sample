package com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.request;

import java.math.BigDecimal;

public class UpdatePriceRequest {
    
    private BigDecimal newPrice;
    
    public UpdatePriceRequest() {
    }
    
    public BigDecimal getNewPrice() {
        return newPrice;
    }
    
    public void setNewPrice(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }
}
