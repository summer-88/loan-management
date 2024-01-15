package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Entity for holding interest recalculation setting, details will be copied from product directly
 *
 * @author conflux
 */

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_recalculation_details")
public class LoanInterestRecalculationDetails extends BaseEntity<LoanInterestRecalculationDetails> {

  @Serial
  private static final long serialVersionUID = 613813661689172017L;
  @OneToOne
  @JoinColumn(name = "product_id", nullable = false)
  private Loan loan;

  @Enumerated(EnumType.STRING)
  @Column(name = "compound_type", nullable = false)
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

  @Enumerated(EnumType.STRING)
  @Column(name = "reschedule_strategy", nullable = false)
  private LoanRescheduleStrategyMethod rescheduleStrategyMethod;

  @Enumerated(EnumType.STRING)
  @Column(name = "rest_frequency_type", nullable = false)
  private RecalculationFrequencyType restFrequencyType;

  @Column(name = "rest_frequency_interval", nullable = false)
  private Integer restInterval;

  @Column(name = "rest_frequency_nth_day_enum")
  private Integer restFrequencyNthDay;

  @Column(name = "rest_frequency_weekday_enum")
  private Integer restFrequencyWeekday;

  @Column(name = "rest_frequency_on_day")
  private Integer restFrequencyOnDay;

  @Enumerated(EnumType.STRING)
  @Column(name = "compounding_frequency_type")
  private RecalculationFrequencyType compoundingFrequencyType;

  @Column(name = "compounding_frequency_interval")
  private Integer compoundingInterval;

  @Column(name = "compounding_frequency_nth_day_enum")
  private Integer compoundingFrequencyNthDay;

  @Column(name = "compounding_frequency_weekday_enum")
  private Integer compoundingFrequencyWeekday;

  @Column(name = "compounding_frequency_on_day")
  private Integer compoundingFrequencyOnDay;

  @Column(name = "arrears_based_on_original_schedule")
  private boolean isArrearsBasedOnOriginalSchedule;

  @Enumerated(EnumType.STRING)
  @Column(name = "pre_close_interest_calculation_strategy")
  private LoanPreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;

  @Column(name = "is_compounding_to_be_posted_as_transaction")
  private Boolean isCompoundingToBePostedAsTransaction;

  @Column(name = "allow_compounding_on_eod")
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

}
