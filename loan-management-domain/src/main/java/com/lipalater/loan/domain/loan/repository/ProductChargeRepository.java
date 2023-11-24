package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ProductChargeRepository extends BaseRepository<ProductCharge, Integer> {

  PageResponse<ProductCharge> findByName(String name, PageQuery pageQuery);
}
