package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.exception;

public class InsufficientStockException extends DomainException {
    
    public InsufficientStockException(String productId, int requested, int available) {
        super(String.format("Insufficient stock for product '%s'. Requested: %d, Available: %d", 
            productId, requested, available));
    }
}
