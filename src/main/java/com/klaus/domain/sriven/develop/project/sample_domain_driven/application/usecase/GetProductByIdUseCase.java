package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.usecase;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.ProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.exception.ProductNotFoundException;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.ProductId;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetProductByIdUseCase {
    
    private final ProductRepository productRepository;
    
    public GetProductByIdUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Transactional(readOnly = true)
    public ProductDTO execute(String id) {
        ProductId productId = ProductId.of(id);
        
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(id));
        
        return ProductDTO.fromDomain(product);
    }
}
