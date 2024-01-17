package com.lipalater.loan.domain.saving.interest;

import com.lipalater.loan.domain.common.model.LocalDateInterval;
import com.lipalater.loan.dto.saving.enums.SavingsCompoundingInterestPeriodType;
import com.lipalater.loan.dto.saving.enums.SavingsInterestCalculationType;
import java.math.BigDecimal;


public interface CompoundingPeriod {

    BigDecimal calculateInterest(SavingsCompoundingInterestPeriodType compoundingInterestPeriodType,
            SavingsInterestCalculationType interestCalculationType, BigDecimal interestFromPreviousPostingPeriod,
            BigDecimal interestRateAsFraction, long daysInYear, BigDecimal minBalanceForInterestCalculation,
            BigDecimal overdraftInterestRateAsFraction, BigDecimal minOverdraftForInterestCalculation);

    LocalDateInterval getPeriodInterval();
}
