package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
@Table(name = "m_loan_transaction_repayment_schedule_mapping")
public class LoanTransactionToRepaymentScheduleMappingEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -2162829113370719920L;

  @ManyToOne(optional = false, cascade = CascadeType.PERSIST)
  @JoinColumn(name = "loan_transaction_id", nullable = false)
  private LoanTransactionEntity loanTransaction;

  @ManyToOne(optional = false, cascade = CascadeType.PERSIST)
  @JoinColumn(name = "loan_repayment_schedule_id", nullable = false)
  private LoanRepaymentScheduleInstallmentEntity installment;

  @Column(name = "principal_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal principalPortion;

  @Column(name = "interest_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestPortion;

  @Column(name = "fee_charges_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeChargesPortion;

  @Column(name = "penalty_charges_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyChargesPortion;

  @Column(name = "amount", scale = 6, precision = 19)
  private BigDecimal amount;
}
