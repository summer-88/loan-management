package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.accrual.PostPeriodicAccrualRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface AccrualService {

  SingleResponse<Result> executePeriodicAccrualAccounting(
      PostPeriodicAccrualRequest postPeriodicAccrualRequest);
}
