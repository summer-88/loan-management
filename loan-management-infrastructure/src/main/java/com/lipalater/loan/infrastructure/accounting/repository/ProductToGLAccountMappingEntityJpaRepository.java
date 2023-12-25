package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.infrastructure.accounting.entity.ProductToGLAccountMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductToGLAccountMappingEntityJpaRepository extends
    JpaRepository<ProductToGLAccountMappingEntity, Long> {

}