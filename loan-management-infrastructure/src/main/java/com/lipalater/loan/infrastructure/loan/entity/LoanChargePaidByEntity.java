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
@Table(name = "m_loan_charge_paid_by")
public class LoanChargePaidByEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 1191991878080435987L;

  @ManyToOne
  @JoinColumn(name = "loan_transaction_id", nullable = false)
  private LoanTransactionEntity loanTransaction;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_charge_id", nullable = false)
  private LoanChargeEntity loanCharge;

  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;

  @Column(name = "installment_number", nullable = true)
  private Integer installmentNumber;
}
