package com.lipalater.loan.dto.loan.product.enums;

public enum ChargeAppliesTo {
  LOAN,
  SAVINGS,
  SHARES,
  ;

  public boolean isLoanCharge() {
    return this.equals(ChargeAppliesTo.LOAN);
  }
}
