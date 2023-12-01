package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ProductRepository extends BaseRepository<Product, Integer> {

  PageResponse<Product> findAll(LoanProductListQry loanProductListQry);

  Product changeStatus(Integer id, String status);
}
