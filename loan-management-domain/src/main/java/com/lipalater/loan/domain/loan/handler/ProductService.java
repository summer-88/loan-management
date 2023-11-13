package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.dto.LoanListQry;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

import java.util.List;

public interface ProductService {

    Integer save(Product product);

    Product findById(Integer id);

    PageResponse<Product> findAll(LoanProductListQry loanProductListQry);

    Integer changeStatus(Integer id, String status);
}
