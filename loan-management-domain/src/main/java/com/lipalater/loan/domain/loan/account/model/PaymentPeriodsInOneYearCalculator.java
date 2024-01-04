package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import java.time.LocalDate;

public interface PaymentPeriodsInOneYearCalculator {

  Integer calculate(PeriodFrequencyType repaymentFrequencyType);

  double calculatePortionOfRepaymentPeriodInterestChargingGrace(LocalDate repaymentPeriodStartDate,
      LocalDate scheduledDueDate,
      LocalDate interestChargedFromLocalDate, PeriodFrequencyType repaymentPeriodFrequencyType,
      Integer repaidEvery);

}
