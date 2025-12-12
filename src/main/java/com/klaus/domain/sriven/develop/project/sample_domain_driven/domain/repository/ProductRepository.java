package com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.repository;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    
    Product save(Product product);
    
    Optional<Product> findById(ProductId id);
    
    List<Product> findAll();
    
    List<Product> findByNameContaining(String name);
    
    void deleteById(ProductId id);
    
    boolean existsById(ProductId id);
}
