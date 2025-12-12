package com.klaus.domain.sriven.develop.project.sample_domain_driven.application.usecase;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.ProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.model.Product;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GetAllProductsUseCase {
    
    private final ProductRepository productRepository;
    
    public GetAllProductsUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Transactional(readOnly = true)
    public List<ProductDTO> execute() {
        List<Product> products = productRepository.findAll();
        
        return products.stream()
            .map(ProductDTO::fromDomain)
            .collect(Collectors.toList());
    }
}
