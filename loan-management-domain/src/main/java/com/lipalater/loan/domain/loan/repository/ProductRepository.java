package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.LoanListQry;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

import java.util.List;

public interface ProductRepository extends BaseRepository<Product,Integer> {

    PageResponse<Product> findAll(LoanProductListQry loanProductListQry);

    Product changeStatus(Integer id, String status);
}
