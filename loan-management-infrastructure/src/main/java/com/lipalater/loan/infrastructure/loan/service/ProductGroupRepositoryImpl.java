package com.lipalater.loan.infrastructure.loan.service;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.enums.GroupType;
import com.lipalater.loan.dto.product.group.ProductGroupListQry;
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

  @Override
  @Transactional
  public ProductGroup save(ProductGroup productGroup) {
    if (productGroup.getParent() != null) {
      ProductGroup productGroupEntity = productGroupJpaRepository.findById(
              productGroup.getParent().getId())
          .orElseThrow(
              () -> ExceptionFactory.notFound(EntityName.PRODUCT_GROUP,
                  productGroup.getParent().getId()));
      productGroup.setHierarchy(productGroupEntity.getHierarchy() + 1);
    } else {
      productGroup.setHierarchy(1);
    }
    return productGroupJpaRepository.save(productGroup);
  }

  @Override
  @Transactional
  public Optional<ProductGroup> find(Long id) {
    return productGroupJpaRepository.findById(id);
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
    return productGroupJpaRepository.findByNameIgnoreCase(name)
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
        .sorted(Comparator.comparing(ProductGroup::getUpdatedAt).reversed())
        .toList();
  }

  @Override
  @Transactional
  public boolean existsByParentId(Long parentId) {
    return productGroupJpaRepository.existsByParentId(parentId);
  }
}
