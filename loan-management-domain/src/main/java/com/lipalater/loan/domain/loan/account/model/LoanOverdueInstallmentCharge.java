package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import lombok.Getter;


public class LoanOverdueInstallmentCharge extends AuditableModel {

  private LoanCharge loancharge;

  @Getter
  private LoanRepaymentScheduleInstallment installment;

  private Integer frequencyNumber;

  public LoanOverdueInstallmentCharge() {

  }

  public LoanOverdueInstallmentCharge(final LoanCharge loancharge,
      final LoanRepaymentScheduleInstallment installment,
      final Integer frequencyNumber) {
    this.loancharge = loancharge;
    this.installment = installment;
    this.frequencyNumber = frequencyNumber;
  }

  public void updateLoanRepaymentScheduleInstallment(
      LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment) {
    this.installment = loanRepaymentScheduleInstallment;
  }

}
