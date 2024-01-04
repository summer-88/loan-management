package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;

/**
 * Entity for holding interest recalculation setting, details will be copied from product directly
 *
 * @author conflux
 */


public class LoanInterestRecalculationDetails extends BaseModel {

  private Loan loan;

  /**
   * {@link InterestRecalculationCompoundingMethod}
   */
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

  /**
   * {@link LoanRescheduleStrategyMethod}
   */
  private Integer rescheduleStrategyMethod;

  private Integer restFrequencyType;

  private Integer restInterval;

  private Integer restFrequencyNthDay;

  private Integer restFrequencyWeekday;

  private Integer restFrequencyOnDay;

  private Integer compoundingFrequencyType;

  private Integer compoundingInterval;

  private Integer compoundingFrequencyNthDay;
  private Integer compoundingFrequencyWeekday;
  private Integer compoundingFrequencyOnDay;

  private Boolean isCompoundingToBePostedAsTransaction;
  private Boolean allowCompoundingOnEod;

  protected LoanInterestRecalculationDetails() {
    // Default constructor for jpa repository
  }

  private LoanInterestRecalculationDetails(
      final InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod,
      final Integer rescheduleStrategyMethod,
      final Integer restFrequencyType, final Integer restInterval,
      final Integer restFrequencyNthDay, Integer restFrequencyWeekday,
      Integer restFrequencyOnDay, Integer compoundingFrequencyType, Integer compoundingInterval,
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
        loanProductInterestRecalculationDetails.getRescheduleStrategyMethod().getValue(),
        loanProductInterestRecalculationDetails.getRestFrequencyType().getValue(),
        loanProductInterestRecalculationDetails.getRestInterval(),
        loanProductInterestRecalculationDetails.getRestFrequencyNthDay(),
        loanProductInterestRecalculationDetails.getRestFrequencyWeekday(),
        loanProductInterestRecalculationDetails.getRestFrequencyOnDay(),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyType().getValue(),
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

  public InterestRecalculationCompoundingMethod getInterestRecalculationCompoundingMethod() {
    return this.interestRecalculationCompoundingMethod;
  }

  public LoanRescheduleStrategyMethod getRescheduleStrategyMethod() {
    return LoanRescheduleStrategyMethod.fromInt(this.rescheduleStrategyMethod);
  }

  public RecalculationFrequencyType getRestFrequencyType() {
    return RecalculationFrequencyType.fromInt(this.restFrequencyType);
  }

  public Integer getRestInterval() {
    return this.restInterval;
  }

  public RecalculationFrequencyType getCompoundingFrequencyType() {
    return RecalculationFrequencyType.fromInt(this.compoundingFrequencyType);
  }

  public Integer getCompoundingInterval() {
    return this.compoundingInterval;
  }

  public Integer getRestFrequencyNthDay() {
    return this.restFrequencyNthDay;
  }

  public Integer getRestFrequencyWeekday() {
    return this.restFrequencyWeekday;
  }

  public Integer getRestFrequencyOnDay() {
    return this.restFrequencyOnDay;
  }

  public Integer getCompoundingFrequencyNthDay() {
    return this.compoundingFrequencyNthDay;
  }

  public Integer getCompoundingFrequencyWeekday() {
    return this.compoundingFrequencyWeekday;
  }

  public Integer getCompoundingFrequencyOnDay() {
    return this.compoundingFrequencyOnDay;
  }

  public boolean isCompoundingToBePostedAsTransaction() {
    return null == this.isCompoundingToBePostedAsTransaction ? false
        : this.isCompoundingToBePostedAsTransaction;
  }

  public boolean getAllowCompoundingOnEod() {
    return this.allowCompoundingOnEod;
  }
}
