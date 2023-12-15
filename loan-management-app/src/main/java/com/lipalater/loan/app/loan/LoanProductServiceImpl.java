package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.LoanProductService;
import com.lipalater.loan.app.loan.executor.LoanProductQueryExecutor;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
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
  public SingleResponse<LoanProductDTO> detail(Long id) {
    return SingleResponse.of(null);
  }

  @Override
  public SingleResponse<Result> changeStatus(Long id, String status) {
    return SingleResponse.of(
        Result.builder().resourceId(1L)
            .build());
  }

  @Override
  public PageResponse<LoanProductDTO> page(LoanProductListQry loanProductListQry) {
    PageResponse<LoanProduct> pageResponse = loanProductQueryExecutor.page(loanProductListQry);
    return PageResponse.of(null, 1, 1, 1);
  }
}
