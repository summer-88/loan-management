package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.product.group.ProductGroupListQry;
import java.util.List;

public interface ProductGroupRepository extends BaseRepository<ProductGroup, Long> {

  ProductGroup findByNameIgnoreCase(String name);

  List<ProductGroup> findList(ProductGroupListQry productGroupListQry);

  boolean existsByParentId(Long parentId);
}
