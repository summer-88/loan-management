package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanChargeNotFoundException extends BaseException {

  public LoanChargeNotFoundException(final Long id) {
    super("error.msg.loanCharge.id.invalid",
        "Loan charge with identifier " + id + " does not exist");
  }

  public LoanChargeNotFoundException(final Long id, final Long loanId) {
    super("error.msg.loanCharge.id.invalid.for.given.loan",
        "Loan charge with identifier " + id + " does not exist for loan " + loanId);
  }
}
