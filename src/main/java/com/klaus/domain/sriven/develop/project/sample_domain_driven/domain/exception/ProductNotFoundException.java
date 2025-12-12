package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.exception;

public class ProductNotFoundException extends DomainException {
    
    public ProductNotFoundException(String productId) {
        super(String.format("Product with id '%s' not found", productId));
    }
}
