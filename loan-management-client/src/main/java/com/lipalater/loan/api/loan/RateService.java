package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostRateRequest;
import com.lipalater.loan.dto.loan.product.PutRateRequest;
import com.lipalater.loan.dto.loan.product.RateDto;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface RateService {
  SingleResponse<RateDto> retrieveRate(Long rateId);

  MultiResponse<RateDto> retrieveRates();

  SingleResponse<Result> createRate(PostRateRequest postRateRequest);

  SingleResponse<Result> updateRate(Long rateId, PutRateRequest putRateRequest);
}
