package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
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
@Table(name = "loan_repayment_schedule")
public class LoanRepaymentScheduleEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 7882415848175043238L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @NotNull
  @Column(name = "loan_id", nullable = false)
  private Integer loanId;

  @Size(max = 32)
  @Column(name = "currency", length = 32)
  private String currency;

  @Column(name = "loan_term_in_days")
  private Integer loanTermInDays;

  @Column(name = "total_principal_disbursed", precision = 16, scale = 6)
  private BigDecimal totalPrincipalDisbursed;

  @Column(name = "total_principal_expected", precision = 16, scale = 6)
  private BigDecimal totalPrincipalExpected;

  @Column(name = "total_principal_paid", precision = 16, scale = 6)
  private BigDecimal totalPrincipalPaid;

  @Column(name = "total_interest_charged", precision = 16, scale = 6)
  private BigDecimal totalInterestCharged;

  @Column(name = "total_fee_charges_charged", precision = 16, scale = 6)
  private BigDecimal totalFeeChargesCharged;

  @Column(name = "total_penalty_charges_charged", precision = 16, scale = 6)
  private BigDecimal totalPenaltyChargesCharged;

  @Column(name = "total_waived", precision = 16, scale = 6)
  private BigDecimal totalWaived;

  @Column(name = "total_written_off", precision = 16, scale = 6)
  private BigDecimal totalWrittenOff;

  @Column(name = "total_repayment_expected", precision = 16, scale = 6)
  private BigDecimal totalRepaymentExpected;

  @Column(name = "total_repayment", precision = 16, scale = 6)
  private BigDecimal totalRepayment;

  @Column(name = "total_paid_in_advance", precision = 16, scale = 6)
  private BigDecimal totalPaidInAdvance;

  @Column(name = "total_paid_late", precision = 16, scale = 6)
  private BigDecimal totalPaidLate;

  @Column(name = "total_outstanding", precision = 16, scale = 6)
  private BigDecimal totalOutstanding;

  @Column(name = "internal_rate_of_return", precision = 10, scale = 6)
  private BigDecimal internalRateOfReturn;
}