package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Table(name = "loan_period")
public class LoanPeriodEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 1451752235557569465L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @NotNull
  @Column(name = "loan_id", nullable = false)
  private Integer loanId;

  @NotNull
  @Column(name = "period", nullable = false)
  private Integer period;

  @Column(name = "from_date")
  private LocalDate fromDate;

  @Column(name = "due_date")
  private LocalDate dueDate;

  @Column(name = "complete")
  private Boolean complete;

  @Column(name = "days_in_period")
  private Integer daysInPeriod;

  @Column(name = "principal_original_due", precision = 16, scale = 6)
  private BigDecimal principalOriginalDue;

  @Column(name = "principal_due", precision = 16, scale = 6)
  private BigDecimal principalDue;

  @Column(name = "principal_paid", precision = 16, scale = 6)
  private BigDecimal principalPaid;

  @Column(name = "principal_written_off", precision = 16, scale = 6)
  private BigDecimal principalWrittenOff;

  @Column(name = "principal_outstanding", precision = 16, scale = 6)
  private BigDecimal principalOutstanding;

  @Column(name = "principal_loan_balance_outstanding", precision = 16, scale = 6)
  private BigDecimal principalLoanBalanceOutstanding;

  @Column(name = "interest_original_due", precision = 16, scale = 6)
  private BigDecimal interestOriginalDue;

  @Column(name = "interest_due", precision = 16, scale = 6)
  private BigDecimal interestDue;

  @Column(name = "interest_paid", precision = 16, scale = 6)
  private BigDecimal interestPaid;

  @Column(name = "interest_waived", precision = 16, scale = 6)
  private BigDecimal interestWaived;

  @Column(name = "interest_written_off", precision = 16, scale = 6)
  private BigDecimal interestWrittenOff;

  @Column(name = "interest_outstanding", precision = 16, scale = 6)
  private BigDecimal interestOutstanding;

  @Column(name = "fee_charges_due", precision = 16, scale = 6)
  private BigDecimal feeChargesDue;

  @Column(name = "fee_charges_paid", precision = 16, scale = 6)
  private BigDecimal feeChargesPaid;

  @Column(name = "fee_charges_waived", precision = 16, scale = 6)
  private BigDecimal feeChargesWaived;

  @Column(name = "fee_charges_written_off", precision = 16, scale = 6)
  private BigDecimal feeChargesWrittenOff;

  @Column(name = "fee_charges_outstanding", precision = 16, scale = 6)
  private BigDecimal feeChargesOutstanding;

  @Column(name = "penalty_charges_due", precision = 16, scale = 6)
  private BigDecimal penaltyChargesDue;

  @Column(name = "penalty_charges_paid", precision = 16, scale = 6)
  private BigDecimal penaltyChargesPaid;

  @Column(name = "penalty_charges_waived", precision = 16, scale = 6)
  private BigDecimal penaltyChargesWaived;

  @Column(name = "penalty_charges_written_off", precision = 16, scale = 6)
  private BigDecimal penaltyChargesWrittenOff;

  @Column(name = "penalty_charges_outstanding", precision = 16, scale = 6)
  private BigDecimal penaltyChargesOutstanding;

  @Column(name = "total_original_due_for_period", precision = 16, scale = 6)
  private BigDecimal totalOriginalDueForPeriod;

  @Column(name = "total_due_for_period", precision = 16, scale = 6)
  private BigDecimal totalDueForPeriod;

  @Column(name = "total_paid_for_period", precision = 16, scale = 6)
  private BigDecimal totalPaidForPeriod;

  @Column(name = "total_paid_in_advance_for_period", precision = 16, scale = 6)
  private BigDecimal totalPaidInAdvanceForPeriod;

  @Column(name = "total_paid_late_for_period", precision = 16, scale = 6)
  private BigDecimal totalPaidLateForPeriod;

  @Column(name = "total_waived_for_period", precision = 16, scale = 6)
  private BigDecimal totalWaivedForPeriod;

  @Column(name = "total_written_off_for_period", precision = 16, scale = 6)
  private BigDecimal totalWrittenOffForPeriod;

  @Column(name = "total_outstanding_for_period", precision = 16, scale = 6)
  private BigDecimal totalOutstandingForPeriod;

  @Column(name = "total_overdue", precision = 16, scale = 6)
  private BigDecimal totalOverdue;

  @Column(name = "total_actual_cost_of_loan_for_period", precision = 16, scale = 6)
  private BigDecimal totalActualCostOfLoanForPeriod;

  @Column(name = "total_installment_amount_for_period", precision = 16, scale = 6)
  private BigDecimal totalInstallmentAmountForPeriod;

  @Column(name = "modified_by_holiday", precision = 16, scale = 6)
  private BigDecimal modifiedByHoliday;
}