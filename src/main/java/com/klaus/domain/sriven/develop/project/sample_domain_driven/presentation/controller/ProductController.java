package com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.controller;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.CreateProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.ProductDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.UpdateProductPriceDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.dto.UpdateStockDTO;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.application.usecase.*;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.request.CreateProductRequest;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.request.UpdatePriceRequest;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.request.UpdateStockRequest;
import com.klaus.domain.sriven.develop.project.sample_domain_driven.presentation.response.ProductResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    private final CreateProductUseCase createProductUseCase;
    private final GetProductByIdUseCase getProductByIdUseCase;
    private final GetAllProductsUseCase getAllProductsUseCase;
    private final UpdateProductPriceUseCase updateProductPriceUseCase;
    private final UpdateStockUseCase updateStockUseCase;
    
    public ProductController(
            CreateProductUseCase createProductUseCase,
            GetProductByIdUseCase getProductByIdUseCase,
            GetAllProductsUseCase getAllProductsUseCase,
            UpdateProductPriceUseCase updateProductPriceUseCase,
            UpdateStockUseCase updateStockUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.getProductByIdUseCase = getProductByIdUseCase;
        this.getAllProductsUseCase = getAllProductsUseCase;
        this.updateProductPriceUseCase = updateProductPriceUseCase;
        this.updateStockUseCase = updateStockUseCase;
    }
    
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest request) {
        CreateProductDTO dto = new CreateProductDTO(
            request.getName(),
            request.getDescription(),
            request.getPrice(),
            request.getCurrency(),
            request.getInitialStock()
        );
        
        ProductDTO productDTO = createProductUseCase.execute(dto);
        ProductResponse response = ProductResponse.fromDTO(productDTO);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable String id) {
        ProductDTO productDTO = getProductByIdUseCase.execute(id);
        ProductResponse response = ProductResponse.fromDTO(productDTO);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        List<ProductDTO> products = getAllProductsUseCase.execute();
        List<ProductResponse> response = products.stream()
            .map(ProductResponse::fromDTO)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}/price")
    public ResponseEntity<ProductResponse> updatePrice(
            @PathVariable String id,
            @RequestBody UpdatePriceRequest request) {
        UpdateProductPriceDTO dto = new UpdateProductPriceDTO(request.getNewPrice());
        ProductDTO productDTO = updateProductPriceUseCase.execute(id, dto);
        ProductResponse response = ProductResponse.fromDTO(productDTO);
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}/stock/add")
    public ResponseEntity<ProductResponse> addStock(
            @PathVariable String id,
            @RequestBody UpdateStockRequest request) {
        UpdateStockDTO dto = new UpdateStockDTO(request.getQuantity());
        ProductDTO productDTO = updateStockUseCase.addStock(id, dto);
        ProductResponse response = ProductResponse.fromDTO(productDTO);
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}/stock/reduce")
    public ResponseEntity<ProductResponse> reduceStock(
            @PathVariable String id,
            @RequestBody UpdateStockRequest request) {
        UpdateStockDTO dto = new UpdateStockDTO(request.getQuantity());
        ProductDTO productDTO = updateStockUseCase.reduceStock(id, dto);
        ProductResponse response = ProductResponse.fromDTO(productDTO);
        
        return ResponseEntity.ok(response);
    }
}
