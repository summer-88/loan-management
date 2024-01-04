package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.account.data.LoanSchedulePeriodData;
import com.lipalater.loan.domain.loan.model.Money;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;


public interface LoanScheduleModelPeriod {

  LoanSchedulePeriodData toData();

  boolean isRepaymentPeriod();

  Integer periodNumber();

  LocalDate periodFromDate();

  LocalDate periodDueDate();

  BigDecimal principalDue();

  BigDecimal interestDue();

  BigDecimal feeChargesDue();

  BigDecimal penaltyChargesDue();

  void addLoanCharges(BigDecimal feeCharge, BigDecimal penaltyCharge);

  boolean isRecalculatedInterestComponent();

  void addPrincipalAmount(Money principalDue);

  void addInterestAmount(Money interestDue);

  Set<LoanInterestRecalculationAdditionalDetails> getLoanCompoundingDetails();

  void setEMIFixedSpecificToInstallmentTrue();

  boolean isEMIFixedSpecificToInstallment();

  BigDecimal rescheduleInterestPortion();

  void setRescheduleInterestPortion(BigDecimal rescheduleInterestPortion);
}
