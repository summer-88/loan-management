package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Entity for capturing interest recalculation settings
 *
 * @author conflux
 */
@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@NoArgsConstructor
@Entity
@Table(name = "m_product_loan_recalculation_details")
public class LoanProductInterestRecalculationDetails extends
    BaseEntity<LoanProductInterestRecalculationDetails> {

  @Serial
  private static final long serialVersionUID = -1791769519134515159L;
  @OneToOne
  @JoinColumn(name = "product_id", nullable = false)
  private LoanProduct loanProduct;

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


  private LoanProductInterestRecalculationDetails(
      final InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod,
      final LoanRescheduleStrategyMethod rescheduleStrategyMethod,
      final RecalculationFrequencyType restFrequencyType, final Integer restInterval,
      final Integer restFrequencyNthDay, final Integer restFrequencyOnDay,
      final Integer restFrequencyWeekday,
      RecalculationFrequencyType compoundingFrequencyType, Integer compoundingInterval,
      final Integer compoundingFrequencyNthDay,
      final Integer compoundingFrequencyOnDay, final Integer compoundingFrequencyWeekday,
      final boolean isArrearsBasedOnOriginalSchedule,
      final LoanPreClosureInterestCalculationStrategy preCloseInterestCalculationStrategy,
      final boolean isCompoundingToBePostedAsTransaction, final boolean allowCompoundingOnEod) {
    this.interestRecalculationCompoundingMethod = interestRecalculationCompoundingMethod;
    this.rescheduleStrategyMethod = rescheduleStrategyMethod;
    this.restFrequencyType = restFrequencyType;
    this.restInterval = restInterval;
    this.restFrequencyNthDay = restFrequencyNthDay;
    this.restFrequencyOnDay = restFrequencyOnDay;
    this.restFrequencyWeekday = restFrequencyWeekday;
    this.compoundingFrequencyType = compoundingFrequencyType;
    this.compoundingInterval = compoundingInterval;
    this.compoundingFrequencyNthDay = compoundingFrequencyNthDay;
    this.compoundingFrequencyOnDay = compoundingFrequencyOnDay;
    this.compoundingFrequencyWeekday = compoundingFrequencyWeekday;
    this.isArrearsBasedOnOriginalSchedule = isArrearsBasedOnOriginalSchedule;
    this.preClosureInterestCalculationStrategy = preCloseInterestCalculationStrategy;
    this.isCompoundingToBePostedAsTransaction = isCompoundingToBePostedAsTransaction;
    this.allowCompoundingOnEod = allowCompoundingOnEod;
  }

  public static LoanProductInterestRecalculationDetails createFrom(
      final PostLoanProductsRequest postLoanProductsRequest) {

    final InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod = postLoanProductsRequest.getInterestRecalculationCompoundingMethod();

    final LoanRescheduleStrategyMethod loanRescheduleStrategyMethod = postLoanProductsRequest.getRescheduleStrategyMethod();

    final RecalculationFrequencyType frequencyType = postLoanProductsRequest.getRecalculationRestFrequencyType();
    final Integer recurrenceOnNthDay = postLoanProductsRequest.getRecalculationRestFrequencyNthDayType();
    final Integer recurrenceOnDay = postLoanProductsRequest.getRecalculationRestFrequencyOnDayType();
    final Integer recurrenceOnWeekday = postLoanProductsRequest.getRecalculationRestFrequencyDayOfWeekType();
    Integer recurrenceInterval = postLoanProductsRequest.getRecalculationRestFrequencyInterval();
    final boolean isArrearsBasedOnOriginalSchedule = postLoanProductsRequest.getIsArrearsBasedOnOriginalSchedule();

    if (frequencyType.isSameAsRepayment()) {
      recurrenceInterval = 0;
    }

    Integer compoundingInterval = null;
    Integer compoundingRecurrenceOnNthDay = null;
    Integer compoundingRecurrenceOnDay = null;
    Integer compoundingRecurrenceOnWeekday = null;
    boolean allowCompoundingOnEod = false;
    RecalculationFrequencyType compoundingFrequencyType = postLoanProductsRequest.getRecalculationCompoundingFrequencyType();
    if (interestRecalculationCompoundingMethod.isCompoundingEnabled()) {
      compoundingInterval = postLoanProductsRequest.getRecalculationCompoundingFrequencyInterval();

      if (compoundingFrequencyType.isSameAsRepayment()) {
        recurrenceInterval = 0;
      }
      compoundingRecurrenceOnNthDay = postLoanProductsRequest.getRecalculationCompoundingFrequencyNthDayType();
      compoundingRecurrenceOnDay = postLoanProductsRequest.getRecalculationCompoundingFrequencyOnDayType();
      compoundingRecurrenceOnWeekday = postLoanProductsRequest.getRecalculationCompoundingFrequencyDayOfWeekType();
      if (!compoundingFrequencyType.isDaily()) {
        allowCompoundingOnEod = postLoanProductsRequest.getAllowCompoundingOnEod();
      }
    }

    LoanPreClosureInterestCalculationStrategy preCloseInterestCalculationStrategy = postLoanProductsRequest.getPreClosureInterestCalculationStrategy();
    if (preCloseInterestCalculationStrategy == null) {
      preCloseInterestCalculationStrategy = LoanPreClosureInterestCalculationStrategy.TILL_PRE_CLOSURE_DATE;
    }

    final boolean isCompoundingToBePostedAsTransaction = postLoanProductsRequest.getIsCompoundingToBePostedAsTransaction();

    return new LoanProductInterestRecalculationDetails(interestRecalculationCompoundingMethod,
        loanRescheduleStrategyMethod,
        frequencyType, recurrenceInterval, recurrenceOnNthDay, recurrenceOnDay, recurrenceOnWeekday,
        compoundingFrequencyType, compoundingInterval, compoundingRecurrenceOnNthDay,
        compoundingRecurrenceOnDay,
        compoundingRecurrenceOnWeekday, isArrearsBasedOnOriginalSchedule,
        preCloseInterestCalculationStrategy,
        isCompoundingToBePostedAsTransaction, allowCompoundingOnEod);
  }

  public void updateProduct(final LoanProduct loanProduct) {
    this.loanProduct = loanProduct;
  }

  public boolean isArrearsBasedOnOriginalSchedule() {
    return this.isArrearsBasedOnOriginalSchedule;
  }

}
