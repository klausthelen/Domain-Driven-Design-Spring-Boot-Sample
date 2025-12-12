package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.service;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Money;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class PricingService {
    
    private static final BigDecimal TAX_RATE = new BigDecimal("0.19");
    
    public Money calculateTotalPrice(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        
        Money basePrice = product.getPrice();
        Money totalBeforeTax = basePrice.multiply(quantity);
        
        return applyTax(totalBeforeTax);
    }
    
    public Money applyTax(Money amount) {
        BigDecimal taxAmount = amount.getAmount()
            .multiply(TAX_RATE)
            .setScale(2, RoundingMode.HALF_UP);
        
        Money tax = new Money(taxAmount, amount.getCurrency());
        return amount.add(tax);
    }
    
    public Money calculateBulkDiscount(Money totalAmount, int quantity) {
        BigDecimal discountRate = BigDecimal.ZERO;
        
        if (quantity >= 100) {
            discountRate = new BigDecimal("0.15");
        } else if (quantity >= 50) {
            discountRate = new BigDecimal("0.10");
        } else if (quantity >= 10) {
            discountRate = new BigDecimal("0.05");
        }
        
        BigDecimal discountAmount = totalAmount.getAmount()
            .multiply(discountRate)
            .setScale(2, RoundingMode.HALF_UP);
        
        Money discount = new Money(discountAmount, totalAmount.getCurrency());
        return totalAmount.subtract(discount);
    }
    
    public Money calculateAveragePrice(List<Product> products) {
        if (products == null || products.isEmpty()) {
            throw new IllegalArgumentException("Product list cannot be empty");
        }
        
        String currency = products.get(0).getPrice().getCurrency();
        BigDecimal sum = products.stream()
            .map(p -> p.getPrice().getAmount())
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal average = sum.divide(
            BigDecimal.valueOf(products.size()), 
            2, 
            RoundingMode.HALF_UP
        );
        
        return new Money(average, currency);
    }
}
