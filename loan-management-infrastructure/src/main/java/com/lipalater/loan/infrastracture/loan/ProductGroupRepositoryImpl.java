package com.lipalater.loan.infrastracture.loan;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.infrastracture.loan.entity.ProductGroupEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ProductGroupMapper;
import com.lipalater.loan.infrastracture.loan.repository.ProductGroupJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class ProductGroupRepositoryImpl implements ProductGroupRepository {

  private final ProductGroupJpaRepository productGroupJpaRepository;

  private final ProductGroupMapper productGroupMapper;

  @Override
  public ProductGroup save(ProductGroup productGroup) {
    if (productGroup.getParentId() != null) {
      ProductGroupEntity productGroupEntity = productGroupJpaRepository.findById(productGroup.getParentId())
          .orElseThrow(() -> ExceptionFactory.notFound("Product Group", productGroup.getParentId()));
      productGroup.setHierarchy(productGroupEntity.getHierarchy() + 1);
    } else {
      productGroup.setHierarchy(1);
    }
    ProductGroupEntity entity = productGroupMapper.toEntity(productGroup);
    entity = productGroupJpaRepository.save(entity);
    return productGroupMapper.toDomain(entity);
  }

  @Override
  public Optional<ProductGroup> find(Integer id) {
    return productGroupJpaRepository.findById(id).map(productGroupMapper::toDomain);
  }

  @Override
  public Integer delete(Integer id) {
    return null;
  }

  @Override
  public ProductGroup findByNameIgnoreCase(String name) {
    return productGroupJpaRepository.findByNameIgnoreCase(name).map(productGroupMapper::toDomain).orElse(null);
  }
}
