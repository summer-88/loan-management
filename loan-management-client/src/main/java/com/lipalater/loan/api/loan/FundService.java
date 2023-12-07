package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.fund.FundDto;
import com.lipalater.loan.dto.loan.fund.PostFundRequest;
import com.lipalater.loan.dto.loan.fund.PutFundRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface FundService {

  MultiResponse<FundDto> retrieveFunds();

  SingleResponse<FundDto> retrieveFund(Long fundId);

  SingleResponse<Result> createFund(PostFundRequest postFundRequest);

  SingleResponse<Result> updateFund(Long fundId, PutFundRequest putFundRequest);
}
