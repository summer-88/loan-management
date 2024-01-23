package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface ProductToGLAccountMappingRepository extends
    BaseRepository<ProductToGLAccountMapping, Long> {

  List<ProductToGLAccountMapping> findByGlAccountId(Long glAccountId);
}
