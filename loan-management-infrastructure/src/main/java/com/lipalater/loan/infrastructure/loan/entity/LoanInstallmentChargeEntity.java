package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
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
@Table(name = "m_loan_installment_charge")
public class LoanInstallmentChargeEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -5982291396016964469L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_charge_id", referencedColumnName = "id", nullable = false)
  private LoanChargeEntity loanCharge;

  @ManyToOne
  @JoinColumn(name = "loan_schedule_id", nullable = false)
  private LoanRepaymentScheduleInstallmentEntity installment;

  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;

  @Column(name = "amount_paid_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountPaid;

  @Column(name = "amount_waived_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountWaived;

  @Column(name = "amount_writtenoff_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountWrittenOff;

  @Column(name = "amount_outstanding_derived", scale = 6, precision = 19, nullable = false)
  private BigDecimal amountOutstanding;

  @Column(name = "amount_through_charge_payment", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountThroughChargePayment;

  @Column(name = "is_paid_derived", nullable = false)
  private boolean paid = false;

  @Column(name = "waived", nullable = false)
  private boolean waived = false;
}
