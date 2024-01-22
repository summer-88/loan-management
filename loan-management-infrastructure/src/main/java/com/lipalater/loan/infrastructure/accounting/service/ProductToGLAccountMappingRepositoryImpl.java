package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.infrastructure.accounting.repository.ProductToGLAccountMappingJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ProductToGLAccountMappingRepositoryImpl implements
    ProductToGLAccountMappingRepository {

  private final ProductToGLAccountMappingJpaRepository productToGLAccountMappingJpaRepository;

  @Override
  public ProductToGLAccountMapping save(ProductToGLAccountMapping productToGLAccountMapping) {
    return productToGLAccountMappingJpaRepository.saveAndFlush(productToGLAccountMapping);
  }

  @Override
  public Optional<ProductToGLAccountMapping> find(Long id) {
    return productToGLAccountMappingJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    productToGLAccountMappingJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public List<ProductToGLAccountMapping> findByGlAccountId(Long glAccountId) {
    return productToGLAccountMappingJpaRepository.findByGlAccountId(glAccountId);
  }
}
