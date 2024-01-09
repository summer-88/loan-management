package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.AccrualService;
import com.lipalater.loan.dto.accounting.accrual.PostPeriodicAccrualRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccrualServiceImpl implements AccrualService {

  @Override
  public SingleResponse<Result> executePeriodicAccrualAccounting(
      PostPeriodicAccrualRequest postPeriodicAccrualRequest) {
    return null;
  }
}
