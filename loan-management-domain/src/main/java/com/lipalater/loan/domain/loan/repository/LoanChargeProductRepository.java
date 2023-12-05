package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface LoanChargeProductRepository extends BaseRepository<LoanChargeProduct, Long> {

  PageResponse<LoanChargeProduct> findByName(String name, PageQuery pageQuery);
}
