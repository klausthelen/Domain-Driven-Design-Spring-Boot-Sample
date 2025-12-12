package com.klaus.domain.sriven.develop.project.sample_domain_driven.shared;

import java.time.LocalDateTime;

public abstract class BaseEntity {
    
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
    
    protected BaseEntity() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    protected void updateTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }
}
