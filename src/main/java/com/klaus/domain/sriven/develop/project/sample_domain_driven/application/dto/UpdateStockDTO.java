package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto;

public class UpdateStockDTO {
    
    private int quantity;
    
    public UpdateStockDTO() {
    }
    
    public UpdateStockDTO(int quantity) {
        this.quantity = quantity;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
