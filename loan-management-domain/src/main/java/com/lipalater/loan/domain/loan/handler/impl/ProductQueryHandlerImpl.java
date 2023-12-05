package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.loan.handler.ProductQueryHandler;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.domain.loan.repository.LoanProductRepository;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductQueryHandlerImpl implements ProductQueryHandler {

  private final LoanProductRepository loanProductRepository;

  @Override
  public LoanProduct findById(Long id) {
    return loanProductRepository.find(id).orElse(null);
  }

  @Override
  public PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry) {
    return loanProductRepository.findAll(loanProductListQry);
  }
}
