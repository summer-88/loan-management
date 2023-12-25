package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.infrastructure.accounting.entity.ProductToGLAccountMappingEntity;
import com.lipalater.loan.infrastructure.accounting.mapper.ProductToGLAccountMappingMapper;
import com.lipalater.loan.infrastructure.accounting.repository.ProductToGLAccountMappingEntityJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ProductToGLAccountMappingRepositoryImpl implements
    ProductToGLAccountMappingRepository {

  private final ProductToGLAccountMappingEntityJpaRepository productToGLAccountMappingEntityJpaRepository;

  private final ProductToGLAccountMappingMapper productToGLAccountMappingMapper;

  @Override
  public ProductToGLAccountMapping save(ProductToGLAccountMapping productToGLAccountMapping) {
    ProductToGLAccountMappingEntity entity = productToGLAccountMappingMapper.toEntity(
        productToGLAccountMapping);
    entity = productToGLAccountMappingEntityJpaRepository.saveAndFlush(entity);
    productToGLAccountMappingMapper.updateDomain(entity, productToGLAccountMapping);
    return productToGLAccountMapping;
  }

  @Override
  public Optional<ProductToGLAccountMapping> find(Long id) {
    return productToGLAccountMappingEntityJpaRepository.findById(id)
        .map(productToGLAccountMappingMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    productToGLAccountMappingEntityJpaRepository.deleteById(id);
    return id;
  }
}
