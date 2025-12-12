package com.klaus.domain.sriven.develop.project.sample_domain_driven.infrastructure.persistence.repository;

import com.klaus.domain.sriven.develop.project.sample_domain_driven.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaProductRepository extends JpaRepository<ProductEntity, String> {
    
    List<ProductEntity> findByNameContaining(String name);
}
