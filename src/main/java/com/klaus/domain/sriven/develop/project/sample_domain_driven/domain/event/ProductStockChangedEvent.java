package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.event;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;

public class ProductStockChangedEvent extends DomainEvent {
    
    private final ProductId productId;
    private final int oldStock;
    private final int newStock;
    private final StockChangeType changeType;
    
    public ProductStockChangedEvent(ProductId productId, int oldStock, 
                                   int newStock, StockChangeType changeType) {
        super();
        this.productId = productId;
        this.oldStock = oldStock;
        this.newStock = newStock;
        this.changeType = changeType;
    }
    
    public ProductId getProductId() {
        return productId;
    }
    
    public int getOldStock() {
        return oldStock;
    }
    
    public int getNewStock() {
        return newStock;
    }
    
    public StockChangeType getChangeType() {
        return changeType;
    }
    
    public enum StockChangeType {
        ADDED,
        REDUCED
    }
}
