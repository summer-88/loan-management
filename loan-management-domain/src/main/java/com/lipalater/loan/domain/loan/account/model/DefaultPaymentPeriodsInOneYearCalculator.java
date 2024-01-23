package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.LocalDateInterval;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultPaymentPeriodsInOneYearCalculator implements PaymentPeriodsInOneYearCalculator {

  private static final Logger LOG = LoggerFactory.getLogger(
      DefaultPaymentPeriodsInOneYearCalculator.class);

  @Override
  public Integer calculate(final PeriodFrequencyType repaymentFrequencyType) {

    Integer paymentPeriodsInOneYear = 0;
    switch (repaymentFrequencyType) {
      case DAYS:
        paymentPeriodsInOneYear = 365;
        break;
      case WEEKS:
        paymentPeriodsInOneYear = 52;
        break;
      case MONTHS:
        paymentPeriodsInOneYear = 12;
        break;
      case YEARS:
        paymentPeriodsInOneYear = 1;
        break;
      case INVALID:
        paymentPeriodsInOneYear = 0;
        break;
      case WHOLE_TERM:
        LOG.error("TODO Implement repaymentFrequencyType for WHOLE_TERM");
        break;
    }
    return paymentPeriodsInOneYear;
  }

  @Override
  public double calculatePortionOfRepaymentPeriodInterestChargingGrace(
      final LocalDate repaymentPeriodStartDate,
      final LocalDate scheduledDueDate, final LocalDate interestChargedFromLocalDate,
      final PeriodFrequencyType repaymentPeriodFrequencyType, final Integer repaidEvery) {

    Double periodFraction = Double.valueOf("0.0");

    final LocalDateInterval repaymentPeriod = new LocalDateInterval(repaymentPeriodStartDate,
        scheduledDueDate);

    if (interestChargedFromLocalDate != null && repaymentPeriod.fallsBefore(
        interestChargedFromLocalDate.plusDays(1))) {
      periodFraction = Double.valueOf("1.0");
    } else if (interestChargedFromLocalDate != null && repaymentPeriod.contains(
        interestChargedFromLocalDate)) {

      final int numberOfDaysInterestCalculationGraceInPeriod = Math
          .toIntExact(
              ChronoUnit.DAYS.between(repaymentPeriodStartDate, interestChargedFromLocalDate));
      periodFraction = calculateRepaymentPeriodFraction(repaymentPeriodFrequencyType, repaidEvery,
          numberOfDaysInterestCalculationGraceInPeriod);
    }

    return periodFraction;
  }

  private double calculateRepaymentPeriodFraction(
      final PeriodFrequencyType repaymentPeriodFrequencyType, final Integer every,
      final Integer numberOfDaysInterestCalculationGrace) {

    double fraction = Double.parseDouble("0");
    switch (repaymentPeriodFrequencyType) {
      case DAYS:
        fraction = numberOfDaysInterestCalculationGrace.doubleValue() * every.doubleValue();
        break;
      case WEEKS:
        fraction = numberOfDaysInterestCalculationGrace.doubleValue() / (Double.parseDouble("7.0")
            * every.doubleValue());
        break;
      case MONTHS:
        fraction = numberOfDaysInterestCalculationGrace.doubleValue() / (Double.parseDouble("30.0")
            * every.doubleValue());
        break;
      case YEARS:
        fraction = numberOfDaysInterestCalculationGrace.doubleValue() / (Double.parseDouble("365.0")
            * every.doubleValue());
        break;
      case INVALID:
        fraction = Double.parseDouble("0");
        break;
      case WHOLE_TERM:
        LOG.error("TODO Implement repaymentPeriodFrequencyType for WHOLE_TERM");
        break;
    }
    return fraction;
  }
}
