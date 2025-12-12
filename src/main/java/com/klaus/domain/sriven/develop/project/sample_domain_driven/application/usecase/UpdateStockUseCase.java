package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.usecase;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.ProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.UpdateStockDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.exception.ProductNotFoundException;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateStockUseCase {
    
    private final ProductRepository productRepository;
    
    public UpdateStockUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Transactional
    public ProductDTO addStock(String id, UpdateStockDTO dto) {
        ProductId productId = ProductId.of(id);
        
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(id));
        
        product.addStock(dto.getQuantity());
        
        Product updatedProduct = productRepository.save(product);
        
        return ProductDTO.fromDomain(updatedProduct);
    }
    
    @Transactional
    public ProductDTO reduceStock(String id, UpdateStockDTO dto) {
        ProductId productId = ProductId.of(id);
        
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(id));
        
        product.reduceStock(dto.getQuantity());
        
        Product updatedProduct = productRepository.save(product);
        
        return ProductDTO.fromDomain(updatedProduct);
    }
}
