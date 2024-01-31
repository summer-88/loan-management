package com.lipalater.loan.dto.product.loan.data;

import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.product.loan.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.product.loan.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.product.loan.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.product.loan.enums.RecalculationFrequencyType;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoanProductInterestRecalculationDetailsData implements Serializable {

  @Serial
  private static final long serialVersionUID = 1976026958696179858L;

  private final Long id;
  private final Long productId;
  private final InterestRecalculationCompoundingMethod interestRecalculationCompoundingType;
  private final LoanRescheduleStrategyMethod rescheduleStrategyType;
  private final RecalculationFrequencyType recalculationRestFrequencyType;
  private final Integer recalculationRestFrequencyInterval;
  private final NthDayType recalculationRestFrequencyNthDay;
  private final DayOfWeekType recalculationRestFrequencyWeekday;
  private final Integer recalculationRestFrequencyOnDay;
  private final RecalculationFrequencyType recalculationCompoundingFrequencyType;
  private final Integer recalculationCompoundingFrequencyInterval;
  private final NthDayType recalculationCompoundingFrequencyNthDay;
  private final DayOfWeekType recalculationCompoundingFrequencyWeekday;
  private final Integer recalculationCompoundingFrequencyOnDay;
  private final boolean isArrearsBasedOnOriginalSchedule;
  private final boolean isCompoundingToBePostedAsTransaction;
  private final LoanPreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;
  private final boolean allowCompoundingOnEod;

  public boolean getIsArrearsBasedOnOriginalSchedule() {
    return isArrearsBasedOnOriginalSchedule;
  }

  public boolean getIsCompoundingToBePostedAsTransaction() {
    return isCompoundingToBePostedAsTransaction;
  }
}
