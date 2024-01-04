package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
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
@Table(name = "m_loan_repayment_schedule")
public class LoanRepaymentScheduleInstallmentEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -6755354074698907932L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", referencedColumnName = "id")
  private LoanEntity loan;

  @Column(name = "installment", nullable = false)
  private Integer installmentNumber;

  @Column(name = "fromdate", nullable = true)
  private LocalDate fromDate;

  @Column(name = "duedate", nullable = false)
  private LocalDate dueDate;

  @Column(name = "principal_amount", scale = 6, precision = 19, nullable = true)
  private BigDecimal principal;

  @Column(name = "principal_completed_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal principalCompleted;

  @Column(name = "principal_writtenoff_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal principalWrittenOff;

  @Column(name = "interest_amount", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestCharged;

  @Column(name = "interest_completed_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestPaid;

  @Column(name = "interest_waived_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestWaived;

  @Column(name = "interest_writtenoff_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestWrittenOff;

  @Column(name = "accrual_interest_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestAccrued;

  @Column(name = "reschedule_interest_portion", scale = 6, precision = 19, nullable = true)
  private BigDecimal rescheduleInterestPortion;

  @Column(name = "fee_charges_amount", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeChargesCharged;

  @Column(name = "fee_charges_completed_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeChargesPaid;

  @Column(name = "fee_charges_writtenoff_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeChargesWrittenOff;

  @Column(name = "fee_charges_waived_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeChargesWaived;

  @Column(name = "accrual_fee_charges_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeAccrued;

  @Column(name = "penalty_charges_amount", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyCharges;

  @Column(name = "penalty_charges_completed_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyChargesPaid;

  @Column(name = "penalty_charges_writtenoff_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyChargesWrittenOff;

  @Column(name = "penalty_charges_waived_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyChargesWaived;

  @Column(name = "accrual_penalty_charges_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyAccrued;

  @Column(name = "total_paid_in_advance_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal totalPaidInAdvance;

  @Column(name = "total_paid_late_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal totalPaidLate;

  @Column(name = "completed_derived", nullable = false)
  private boolean obligationsMet;

  @Column(name = "obligations_met_on_date")
  private LocalDate obligationsMetOnDate;

  @Column(name = "recalculated_interest_component", nullable = false)
  private boolean recalculatedInterestComponent;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER, mappedBy = "loanRepaymentScheduleInstallment")
  private Set<LoanInterestRecalculationAdditionalDetailsEntity> loanCompoundingDetails = new HashSet<>();

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER, mappedBy = "loanRepaymentScheduleInstallment")
  private Set<PostDatedChecksEntity> postDatedChecks = new HashSet<>();

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY, mappedBy = "installment")
  private Set<LoanInstallmentChargeEntity> installmentCharges = new HashSet<>();
}
