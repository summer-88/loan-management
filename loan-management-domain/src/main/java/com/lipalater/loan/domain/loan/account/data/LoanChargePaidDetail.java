package com.lipalater.loan.domain.loan.account.data;


import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.model.Money;

public class LoanChargePaidDetail {

  private final Money amount;
  private final LoanRepaymentScheduleInstallment installment;
  private final boolean isFeeCharge;

  public LoanChargePaidDetail(Money amount, LoanRepaymentScheduleInstallment installment,
      boolean isFeeCharge) {
    this.amount = amount;
    this.installment = installment;
    this.isFeeCharge = isFeeCharge;
  }

  public Money getAmount() {
    return this.amount;
  }

  public LoanRepaymentScheduleInstallment getInstallment() {
    return this.installment;
  }

  public boolean isFeeCharge() {
    return this.isFeeCharge;
  }
}
