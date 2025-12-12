package com.klaus.domain.sriven.develop.project.sample_domain_driven.infrastructure.persistence.mapper;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Money;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.infrastructure.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;

@Component
public class ProductMapper {
    
    public ProductEntity toEntity(Product product) {
        ProductEntity entity = new ProductEntity();
        entity.setId(product.getId().getValue());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPriceAmount(product.getPrice().getAmount());
        entity.setPriceCurrency(product.getPrice().getCurrency());
        entity.setStockQuantity(product.getStockQuantity());
        entity.setStatus(product.getStatus());
        entity.setCreatedAt(product.getCreatedAt());
        entity.setUpdatedAt(product.getUpdatedAt());
        return entity;
    }
    
    public Product toDomain(ProductEntity entity) {
        try {
            Product product = Product.class.getDeclaredConstructor().newInstance();
            
            setPrivateField(product, "id", ProductId.of(entity.getId()));
            setPrivateField(product, "name", entity.getName());
            setPrivateField(product, "description", entity.getDescription());
            setPrivateField(product, "price", new Money(entity.getPriceAmount(), entity.getPriceCurrency()));
            setPrivateField(product, "stockQuantity", entity.getStockQuantity());
            setPrivateField(product, "status", entity.getStatus());
            setPrivateField(product, "createdAt", entity.getCreatedAt());
            setPrivateField(product, "updatedAt", entity.getUpdatedAt());
            
            return product;
        } catch (Exception e) {
            throw new RuntimeException("Error mapping entity to domain", e);
        }
    }
    
    private void setPrivateField(Object target, String fieldName, Object value) 
            throws NoSuchFieldException, IllegalAccessException {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }
}
