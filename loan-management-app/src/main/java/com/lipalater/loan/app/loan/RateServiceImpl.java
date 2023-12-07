package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.RateService;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostRateRequest;
import com.lipalater.loan.dto.loan.product.PutRateRequest;
import com.lipalater.loan.dto.loan.product.RateDto;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RateServiceImpl implements RateService {

  @Override
  public SingleResponse<RateDto> retrieveRate(Long rateId) {
    return null;
  }

  @Override
  public MultiResponse<RateDto> retrieveRates() {
    return null;
  }

  @Override
  public SingleResponse<Result> createRate(PostRateRequest postRateRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> updateRate(Long rateId, PutRateRequest putRateRequest) {
    return null;
  }
}
