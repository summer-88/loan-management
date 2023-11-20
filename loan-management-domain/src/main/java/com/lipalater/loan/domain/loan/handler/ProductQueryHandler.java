package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ProductQueryHandler {

    Product findById(Integer id);

    PageResponse<Product> findAll(LoanProductListQry loanProductListQry);
}
