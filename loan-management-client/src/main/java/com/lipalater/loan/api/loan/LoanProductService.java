package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.loan.product.LoanProductSaveCmd;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanProductService {

  SingleResponse<Result> createLoanProduct(PostLoanProductsRequest postLoanProductsRequest);

  SingleResponse<Result> saveLoanProduct(LoanProductSaveCmd loanProductSaveCmd);

  SingleResponse<LoanProductDTO> detail(Long id);

  SingleResponse<Result> changeStatus(Long id, String status);

  PageResponse<LoanProductDTO> page(LoanProductListQry loanProductListQry);
}
