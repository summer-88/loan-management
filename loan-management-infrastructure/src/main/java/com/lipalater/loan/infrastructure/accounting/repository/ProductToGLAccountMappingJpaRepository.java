package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductToGLAccountMappingJpaRepository extends
    JpaRepository<ProductToGLAccountMapping, Long> {

  List<ProductToGLAccountMapping> findByGlAccountId(Long glAccountId);
}