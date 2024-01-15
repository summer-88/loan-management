package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_tranche_charges")
public class LoanTrancheCharge extends BaseEntity<LoanTrancheCharge> {

  @Serial
  private static final long serialVersionUID = -614062887478881165L;

  @ManyToOne(cascade = CascadeType.ALL, optional = false)
  @JoinColumn(name = "loan_id", nullable = false)
  private Loan loan;
  @ManyToOne(cascade = CascadeType.ALL, optional = false)
  @JoinColumn(name = "charge_id", nullable = false)
  private ChargeProduct charge;

  public LoanTrancheCharge() {

  }

  LoanTrancheCharge(ChargeProduct chargeDefinition) {
    this.charge = chargeDefinition;
  }

  public LoanTrancheCharge(ChargeProduct charge, Loan loan) {
    this.charge = charge;
    this.loan = loan;
  }

  public static LoanTrancheCharge createLoanTrancheCharge(ChargeProduct chargeDefinition) {
    return new LoanTrancheCharge(chargeDefinition);
  }

  public static LoanTrancheCharge createLoanTrancheChargeWithLoan(ChargeProduct chargeDefinition,
      Loan loan) {
    return new LoanTrancheCharge(chargeDefinition, loan);
  }

}
