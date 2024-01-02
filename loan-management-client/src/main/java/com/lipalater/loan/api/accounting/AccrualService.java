package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.accrual.PeriodicAccrualCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface AccrualService {

  SingleResponse<Result> executePeriodicAccrualAccounting(
      PeriodicAccrualCommand periodicAccrualCommand);
}
