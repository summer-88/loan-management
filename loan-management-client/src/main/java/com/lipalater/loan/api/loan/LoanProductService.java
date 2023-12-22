package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.loan.product.PutLoanProductsRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanProductService {

  SingleResponse<Result> createLoanProduct(PostLoanProductsRequest postLoanProductsRequest);

  SingleResponse<LoanProductDTO> retrieveLoanProduct(Long loanProductId);

  SingleResponse<Result> updateLoanProduct(Long loanProductId,
      PutLoanProductsRequest putLoanProductsRequest);

  PageResponse<LoanProductDTO> retrieveAllLoanProducts();
}
