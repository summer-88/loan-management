package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ProductQueryHandler {

  LoanProduct findById(Long id);

  PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry);
}
