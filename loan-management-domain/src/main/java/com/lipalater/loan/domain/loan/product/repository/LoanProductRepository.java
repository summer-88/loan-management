package com.lipalater.loan.domain.loan.product.repository;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface LoanProductRepository extends BaseRepository<LoanProduct, Long> {


  PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry);

  LoanProduct changeStatus(Long id, String status);

}
