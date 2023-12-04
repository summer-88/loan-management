package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.handler.ProductQueryHandler;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanProductQueryExecutor {

  private final ProductQueryHandler productQueryHandler;

  public LoanProduct execute(Long id) {
    return productQueryHandler.findById(id);
  }

  public PageResponse<LoanProduct> page(LoanProductListQry loanProductListQry) {
    return productQueryHandler.findAll(loanProductListQry);
  }
}
