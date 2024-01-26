package com.lipalater.loan.domain.loan.account.service;

import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import java.time.LocalDate;
import java.util.List;


public interface LoanAccrualService {

  void addPeriodicAccruals(LocalDate tilldate,
      List<LoanScheduleAccrualData> loanScheduleAccrualData);

}
