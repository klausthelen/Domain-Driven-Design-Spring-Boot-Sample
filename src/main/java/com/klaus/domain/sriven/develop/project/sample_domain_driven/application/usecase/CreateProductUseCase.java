package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.usecase;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.CreateProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.ProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateProductUseCase {
    
    private final ProductRepository productRepository;
    
    public CreateProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Transactional
    public ProductDTO execute(CreateProductDTO dto) {
        Product product = Product.create(
            dto.getName(),
            dto.getDescription(),
            dto.getPrice(),
            dto.getCurrency(),
            dto.getInitialStock()
        );
        
        Product savedProduct = productRepository.save(product);
        
        return ProductDTO.fromDomain(savedProduct);
    }
}
