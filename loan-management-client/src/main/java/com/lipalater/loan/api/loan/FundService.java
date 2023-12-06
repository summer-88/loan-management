package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.FundDTO;
import com.lipalater.loan.dto.loan.product.PostFundRequest;
import com.lipalater.loan.dto.loan.product.PutFundRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface FundService {

  MultiResponse<FundDTO> retrieveFunds();

  SingleResponse<FundDTO> retrieveFund(Long fundId);

  SingleResponse<Result> createFund(PostFundRequest postFundRequest);

  SingleResponse<Result> updateFund(Long fundId, PutFundRequest putFundRequest);
}
