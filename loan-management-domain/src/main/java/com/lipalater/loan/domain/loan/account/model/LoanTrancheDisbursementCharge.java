package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import lombok.Getter;

public class LoanTrancheDisbursementCharge extends AuditableModel {

  private LoanCharge loancharge;

  @Getter
  private LoanDisbursementDetails loanDisbursementDetails;

  public LoanTrancheDisbursementCharge() {

  }

  public LoanTrancheDisbursementCharge(final LoanCharge loancharge,
      final LoanDisbursementDetails loanDisbursementDetails) {
    this.loancharge = loancharge;
    this.loanDisbursementDetails = loanDisbursementDetails;
  }

}
