package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.LoanProductService;
import com.lipalater.loan.app.loan.executor.LoanProductQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.loan.product.PutLoanProductsRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoanProductServiceImpl implements LoanProductService {

  private final LoanProductQueryExecutor loanProductQueryExecutor;

  @Override
  public SingleResponse<Result> createLoanProduct(PostLoanProductsRequest postLoanProductsRequest) {

    return null;
  }

  @Override
  public SingleResponse<Result> updateLoanProduct(Long loanProductId,
      PutLoanProductsRequest putLoanProductsRequest) {
    return null;
  }

  @Override
  public SingleResponse<LoanProductDTO> retrieveLoanProduct(Long loanProductId) {
    return null;
  }

  @Override
  public PageResponse<LoanProductDTO> retrieveAllLoanProducts() {
    return null;
  }

}
