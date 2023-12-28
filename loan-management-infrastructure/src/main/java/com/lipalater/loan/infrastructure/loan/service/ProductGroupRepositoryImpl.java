package com.lipalater.loan.infrastructure.loan.service;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.enums.GroupType;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import com.lipalater.loan.infrastructure.loan.entity.ProductGroupEntity;
import com.lipalater.loan.infrastructure.loan.mapper.ProductGroupMapper;
import com.lipalater.loan.infrastructure.loan.repository.ProductGroupJpaRepository;
import jakarta.transaction.Transactional;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class ProductGroupRepositoryImpl implements ProductGroupRepository {

  private final ProductGroupJpaRepository productGroupJpaRepository;

  private final ProductGroupMapper productGroupMapper;

  @Override
  @Transactional
  public ProductGroup save(ProductGroup productGroup) {
    if (productGroup.getParentId() != null) {
      ProductGroupEntity productGroupEntity = productGroupJpaRepository.findById(
              productGroup.getParentId())
          .orElseThrow(
              () -> ExceptionFactory.notFound(EntityName.PRODUCT_GROUP,
                  productGroup.getParentId()));
      productGroup.setHierarchy(productGroupEntity.getHierarchy() + 1);
    } else {
      productGroup.setHierarchy(1);
    }
    ProductGroupEntity entity = productGroupMapper.toEntity(productGroup);
    entity = productGroupJpaRepository.save(entity);
    return productGroupMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<ProductGroup> find(Long id) {
    return productGroupJpaRepository.findById(id).map(productGroupMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    productGroupJpaRepository.deleteById(id);
    return id;
  }

  @Override
  @Transactional
  public ProductGroup findByNameIgnoreCase(String name) {
    return productGroupJpaRepository.findByNameIgnoreCase(name).map(productGroupMapper::toDomain)
        .orElse(null);
  }

  @Override
  @Transactional
  public List<ProductGroup> findList(ProductGroupListQry productGroupListQry) {
    return Optional.ofNullable(productGroupListQry)
        .filter(qry -> !CharSequenceUtil.isBlank(qry.getType()))
        .map(qry -> productGroupJpaRepository.findByParentIdIsNullAndType(
            GroupType.valueOf(qry.getType())))
        .orElseGet(productGroupJpaRepository::findByParentIdIsNull)
        .stream()
        .map(productGroupMapper::toDomain)
        .sorted(Comparator.comparing(ProductGroup::getUpdatedAt).reversed())
        .toList();
  }

  @Override
  @Transactional
  public boolean existsByParentId(Long parentId) {
    return productGroupJpaRepository.existsByParentId(parentId);
  }
}
