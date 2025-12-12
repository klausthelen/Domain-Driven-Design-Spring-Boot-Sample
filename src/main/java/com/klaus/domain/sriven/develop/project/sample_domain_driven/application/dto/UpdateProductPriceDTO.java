package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto;

import java.math.BigDecimal;

public class UpdateProductPriceDTO {
    
    private BigDecimal newPrice;
    
    public UpdateProductPriceDTO() {
    }
    
    public UpdateProductPriceDTO(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }
    
    public BigDecimal getNewPrice() {
        return newPrice;
    }
    
    public void setNewPrice(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }
}
