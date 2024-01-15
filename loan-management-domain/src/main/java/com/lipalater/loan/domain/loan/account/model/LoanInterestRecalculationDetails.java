package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity for holding interest recalculation setting, details will be copied from product directly
 *
 * @author conflux
 */

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class LoanInterestRecalculationDetails extends BaseModel implements
    Entity<LoanInterestRecalculationDetails, Long> {

  @Serial
  private static final long serialVersionUID = 613813661689172017L;

  private Loan loan;

  /**
   * {@link InterestRecalculationCompoundingMethod}
   */
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

  /**
   * {@link LoanRescheduleStrategyMethod}
   */
  private LoanRescheduleStrategyMethod rescheduleStrategyMethod;

  private RecalculationFrequencyType restFrequencyType;

  private Integer restInterval;

  private Integer restFrequencyNthDay;

  private Integer restFrequencyWeekday;

  private Integer restFrequencyOnDay;

  private RecalculationFrequencyType compoundingFrequencyType;

  private Integer compoundingInterval;

  private Integer compoundingFrequencyNthDay;
  private Integer compoundingFrequencyWeekday;
  private Integer compoundingFrequencyOnDay;

  private Boolean isCompoundingToBePostedAsTransaction;
  private Boolean allowCompoundingOnEod;

  public LoanInterestRecalculationDetails() {
    // Default constructor for jpa repository
  }

  private LoanInterestRecalculationDetails(
      final InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod,
      final LoanRescheduleStrategyMethod rescheduleStrategyMethod,
      final RecalculationFrequencyType restFrequencyType, final Integer restInterval,
      final Integer restFrequencyNthDay, Integer restFrequencyWeekday,
      Integer restFrequencyOnDay, RecalculationFrequencyType compoundingFrequencyType,
      Integer compoundingInterval,
      Integer compoundingFrequencyNthDay,
      Integer compoundingFrequencyWeekday, Integer compoundingFrequencyOnDay,
      final boolean isCompoundingToBePostedAsTransaction,
      final boolean allowCompoundingOnEod) {
    this.interestRecalculationCompoundingMethod = interestRecalculationCompoundingMethod;
    this.rescheduleStrategyMethod = rescheduleStrategyMethod;
    this.restFrequencyNthDay = restFrequencyNthDay;
    this.restFrequencyWeekday = restFrequencyWeekday;
    this.restFrequencyOnDay = restFrequencyOnDay;
    this.restFrequencyType = restFrequencyType;
    this.restInterval = restInterval;
    this.compoundingFrequencyNthDay = compoundingFrequencyNthDay;
    this.compoundingFrequencyWeekday = compoundingFrequencyWeekday;
    this.compoundingFrequencyOnDay = compoundingFrequencyOnDay;
    this.compoundingFrequencyType = compoundingFrequencyType;
    this.compoundingInterval = compoundingInterval;
    this.isCompoundingToBePostedAsTransaction = isCompoundingToBePostedAsTransaction;
    this.allowCompoundingOnEod = allowCompoundingOnEod;
  }

  public static LoanInterestRecalculationDetails createFrom(
      final LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails) {
    return new LoanInterestRecalculationDetails(
        loanProductInterestRecalculationDetails.getInterestRecalculationCompoundingMethod(),
        loanProductInterestRecalculationDetails.getRescheduleStrategyMethod(),
        loanProductInterestRecalculationDetails.getRestFrequencyType(),
        loanProductInterestRecalculationDetails.getRestInterval(),
        loanProductInterestRecalculationDetails.getRestFrequencyNthDay(),
        loanProductInterestRecalculationDetails.getRestFrequencyWeekday(),
        loanProductInterestRecalculationDetails.getRestFrequencyOnDay(),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyType(),
        loanProductInterestRecalculationDetails.getCompoundingInterval(),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyNthDay(),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyWeekday(),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyOnDay(),
        loanProductInterestRecalculationDetails.getIsCompoundingToBePostedAsTransaction(),
        loanProductInterestRecalculationDetails.getAllowCompoundingOnEod());
  }

  public void updateLoan(final Loan loan) {
    this.loan = loan;
  }


  public boolean isCompoundingToBePostedAsTransaction() {
    return null != this.isCompoundingToBePostedAsTransaction
        && this.isCompoundingToBePostedAsTransaction;
  }

  public boolean getAllowCompoundingOnEod() {
    return this.allowCompoundingOnEod;
  }

  @Override
  public Long id() {
    return getId();
  }
}
