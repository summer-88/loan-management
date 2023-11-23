package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.TransactionType;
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
@Table(name = "loan_transaction")
public class LoanTransactionEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -1306519835499260245L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @NotNull
  @Column(name = "loan_id", nullable = false)
  private Integer loanId;

  @Size(max = 128)
  @NotNull
  @Column(name = "type", nullable = false, length = 128)
  private TransactionType type;

  @Column(name = "type_disbursement")
  private Boolean typeDisbursement;

  @Column(name = "type_repayment_at_disbursement")
  private Boolean typeRepaymentAtDisbursement;

  @Column(name = "type_repayment")
  private Boolean typeRepayment;

  @Column(name = "type_contra")
  private Boolean typeContra;

  @Column(name = "type_waive_interest")
  private Boolean typeWaiveInterest;

  @Column(name = "type_waive_charges")
  private Boolean typeWaiveCharges;

  @Column(name = "type_accrual")
  private Boolean typeAccrual;

  @Column(name = "type_write_off")
  private Boolean typeWriteOff;

  @Column(name = "type_recovery_repayment")
  private Boolean typeRecoveryRepayment;

  @Column(name = "type_initiate_transfer")
  private Boolean typeInitiateTransfer;

  @Column(name = "type_approve_transfer")
  private Boolean typeApproveTransfer;

  @Column(name = "type_withdraw_transfer")
  private Boolean typeWithdrawTransfer;

  @Column(name = "type_reject_transfer")
  private Boolean typeRejectTransfer;

  @Column(name = "type_charge_payment")
  private Boolean typeChargePayment;

  @Column(name = "type_refund")
  private Boolean typeRefund;

  @Column(name = "type_refund_for_active_loans")
  private Boolean typeRefundForActiveLoans;

  @Column(name = "type_suspended_income")
  private Boolean typeSuspendedIncome;

  @Column(name = "type_reverse_suspended_income")
  private Boolean typeReverseSuspendedIncome;

  @NotNull
  @Column(name = "transaction_date", nullable = false)
  private LocalDate transactionDate;

  @Size(max = 32)
  @Column(name = "currency", length = 32)
  private String currency;

  @NotNull
  @Column(name = "amount", nullable = false, precision = 16, scale = 6)
  private BigDecimal amount;

  @Column(name = "principal_portion", precision = 16, scale = 6)
  private BigDecimal principalPortion;

  @Column(name = "interest_portion", precision = 16, scale = 6)
  private BigDecimal interestPortion;

  @Column(name = "fee_charges_portion", precision = 16, scale = 6)
  private BigDecimal feeChargesPortion;

  @Column(name = "penalty_charges_portion", precision = 16, scale = 6)
  private BigDecimal penaltyChargesPortion;

  @Column(name = "overpayment_portion", precision = 16, scale = 6)
  private BigDecimal overpaymentPortion;

  @Column(name = "unrecognized_income_portion", precision = 16, scale = 6)
  private BigDecimal unrecognizedIncomePortion;

  @Column(name = "outstanding_loan_balance", precision = 16, scale = 6)
  private BigDecimal outstandingLoanBalance;

  @Column(name = "submitted_on_date")
  private LocalDate submittedOnDate;

  @Column(name = "manually_reversed")
  private Boolean manuallyReversed;

  @Column(name = "is_reversed")
  private Boolean isReversed;

  @Column(name = "is_prepayment")
  private Boolean isPrepayment;
}