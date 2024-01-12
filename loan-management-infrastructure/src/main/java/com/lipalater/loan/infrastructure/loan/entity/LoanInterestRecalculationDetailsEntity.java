package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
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

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_recalculation_details")
public class LoanInterestRecalculationDetailsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 5532942250232960008L;

  @OneToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  /**
   * {@link InterestRecalculationCompoundingMethod}
   */
  @Enumerated(EnumType.STRING)
  @Column(name = "compound_type_enum", nullable = false)
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

  /**
   * {@link LoanRescheduleStrategyMethod}
   */
  @Enumerated(EnumType.STRING)
  @Column(name = "reschedule_strategy_enum", nullable = false)
  private LoanRescheduleStrategyMethod rescheduleStrategyMethod;

  @Column(name = "rest_frequency_type_enum", nullable = false)
  private RecalculationFrequencyType restFrequencyType;

  @Column(name = "rest_frequency_interval", nullable = false)
  private Integer restInterval;

  @Column(name = "rest_frequency_nth_day_enum", nullable = true)
  private Integer restFrequencyNthDay;

  @Column(name = "rest_frequency_weekday_enum", nullable = true)
  private Integer restFrequencyWeekday;

  @Column(name = "rest_frequency_on_day", nullable = true)
  private Integer restFrequencyOnDay;

  @Enumerated(EnumType.STRING)
  @Column(name = "compounding_frequency_type_enum", nullable = true)
  private RecalculationFrequencyType compoundingFrequencyType;

  @Column(name = "compounding_frequency_interval", nullable = true)
  private Integer compoundingInterval;

  @Column(name = "compounding_frequency_nth_day_enum", nullable = true)
  private Integer compoundingFrequencyNthDay;
  @Column(name = "compounding_frequency_weekday_enum", nullable = true)
  private Integer compoundingFrequencyWeekday;
  @Column(name = "compounding_frequency_on_day", nullable = true)
  private Integer compoundingFrequencyOnDay;

  @Column(name = "is_compounding_to_be_posted_as_transaction")
  private Boolean isCompoundingToBePostedAsTransaction;
  @Column(name = "allow_compounding_on_eod")
  private Boolean allowCompoundingOnEod;
}
