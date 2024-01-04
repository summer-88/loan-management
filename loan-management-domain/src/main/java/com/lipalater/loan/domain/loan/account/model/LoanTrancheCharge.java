package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;


public class LoanTrancheCharge extends BaseModel {

  private Loan loan;

  private ChargeProduct charge;

  LoanTrancheCharge() {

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

  public ChargeProduct getCharge() {
    return charge;
  }
}
