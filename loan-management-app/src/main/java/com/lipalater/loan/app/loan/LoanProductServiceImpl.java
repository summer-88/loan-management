package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.LoanProductService;
import com.lipalater.loan.app.loan.executor.LoanProductQueryExecutor;
import com.lipalater.loan.app.loan.executor.LoanProductSaveCmdExe;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.loan.product.LoanProductSaveCmd;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.loan.mapper.LoanProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoanProductServiceImpl implements LoanProductService {

  private final LoanProductSaveCmdExe loanProductSaveCmdExe;

  private final LoanProductQueryExecutor loanProductQueryExecutor;

  private final LoanProductMapper loanProductMapper;

  @Override
  public SingleResponse<Result> createLoanProduct(PostLoanProductsRequest postLoanProductsRequest) {

    return null;
  }

  @Override
  public SingleResponse<Result> saveLoanProduct(LoanProductSaveCmd loanProductSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(loanProductSaveCmdExe.execute(loanProductSaveCmd).getId())
            .build());
  }

  @Override
  public SingleResponse<LoanProductDTO> detail(Long id) {
    return SingleResponse.of(loanProductMapper.toDTO(loanProductQueryExecutor.execute(id)));
  }

  @Override
  public SingleResponse<Result> changeStatus(Long id, String status) {
    return SingleResponse.of(
        Result.builder().resourceId(loanProductSaveCmdExe.executeStatus(id, status).getId())
            .build());
  }

  @Override
  public PageResponse<LoanProductDTO> page(LoanProductListQry loanProductListQry) {
    PageResponse<LoanProduct> pageResponse = loanProductQueryExecutor.page(loanProductListQry);
    return PageResponse.of(loanProductMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }
}
