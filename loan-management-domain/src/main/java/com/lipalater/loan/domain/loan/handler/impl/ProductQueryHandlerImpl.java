package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.loan.handler.ProductQueryHandler;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductQueryHandlerImpl implements ProductQueryHandler {

  private final ProductRepository productRepository;

  @Override
  public LoanProduct findById(Long id) {
    return productRepository.find(id).orElse(null);
  }

  @Override
  public PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry) {
    return productRepository.findAll(loanProductListQry);
  }
}
