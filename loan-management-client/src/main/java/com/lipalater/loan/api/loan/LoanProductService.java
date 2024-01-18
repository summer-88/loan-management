package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.loan.GetLoanProductPageResponse;
import com.lipalater.loan.dto.product.loan.GetLoanProductsResponse;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.PutLoanProductsRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanProductService {

  SingleResponse<Result> createLoanProduct(PostLoanProductsRequest postLoanProductsRequest);

  SingleResponse<GetLoanProductsResponse> retrieveLoanProduct(Long loanProductId);

  SingleResponse<Result> updateLoanProduct(Long loanProductId,
      PutLoanProductsRequest putLoanProductsRequest);

  PageResponse<GetLoanProductPageResponse> retrieveAllLoanProducts(int pageSize, int pageIndex);
}
