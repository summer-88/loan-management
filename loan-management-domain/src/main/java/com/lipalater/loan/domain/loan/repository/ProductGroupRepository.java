package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface ProductGroupRepository extends BaseRepository<ProductGroup, Integer> {
  ProductGroup findByNameIgnoreCase(String name);
}
