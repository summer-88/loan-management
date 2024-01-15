package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductToGLAccountMappingJpaRepository extends
    JpaRepository<ProductToGLAccountMapping, Long> {

}