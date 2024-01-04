package com.lipalater.loan.domain.loan.product.repository;

import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface LoanChargeProductRepository extends BaseRepository<ChargeProduct, Long> {

  PageResponse<ChargeProduct> findByName(String name, PageQuery pageQuery);


  List<ChargeProduct> findAll();
}
