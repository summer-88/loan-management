package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import java.util.List;

public interface ProductGroupRepository extends BaseRepository<ProductGroup, Integer> {
  ProductGroup findByNameIgnoreCase(String name);

  List<ProductGroup> findList(ProductGroupListQry productGroupListQry);

  boolean existsByParentId(Integer parentId);
}
