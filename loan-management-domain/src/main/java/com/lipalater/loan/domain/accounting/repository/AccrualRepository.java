package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.loan.account.data.LoanChargeData;
import com.lipalater.loan.domain.loan.account.data.LoanInstallmentChargeData;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface AccrualRepository {

  List<LoanScheduleAccrualData> retrievePeriodicAccrualData(LocalDate tillDate);

  List<LoanChargeData> retrieveLoanChargesForAccrual(Long loanId);

  List<LoanChargeData> updateLoanChargesWithUnrecognizedIncome(Long loanId,
      List<LoanChargeData> loanChargeDatas);

  List<LoanInstallmentChargeData> retrieveInstallmentLoanChargesForAccrual(Long loanChargeId);

  List<LoanInstallmentChargeData> updateInstallmentLoanChargesWithUnrecognizedIncome(
      Long loanChargeId,
      final Map<Integer, LoanInstallmentChargeData> installmentChargeDatas);
}
