package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;


/**
 * Entity for capturing interest recalculation settings
 *
 * @author Tony Xia
 */
@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_recalculation_details")
public class LoanProductInterestRecalculationDetailsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -3548272422661442812L;

  @OneToOne
  @JoinColumn(name = "product_id", nullable = false)
  private LoanProductEntity loanProduct;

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

}
