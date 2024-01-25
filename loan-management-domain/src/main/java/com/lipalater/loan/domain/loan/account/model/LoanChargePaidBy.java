package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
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
public class LoanChargePaidBy extends BaseEntity<LoanChargePaidBy> {

  @Serial
  private static final long serialVersionUID = -8425252015335935887L;
  @ManyToOne
  @JoinColumn(name = "loan_transaction_id", nullable = false)
  private LoanTransaction loanTransaction;
  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_charge_id", nullable = false)
  private LoanCharge loanCharge;
  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;
  @Column(name = "installment_number", nullable = true)
  private Integer installmentNumber;

  protected LoanChargePaidBy() {

  }

  public LoanChargePaidBy(final LoanTransaction loanTransaction, final LoanCharge loanCharge,
      final BigDecimal amount,
      Integer installmentNumber) {
    this.loanTransaction = loanTransaction;
    this.loanCharge = loanCharge;
    this.amount = amount;
    this.installmentNumber = installmentNumber;
  }

}
