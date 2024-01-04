package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeModified extends
    BaseException {

  public LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeModified(final Long id) {
    super("error.msg.loan.cannot.modify.loan.in.its.present.state",
        "Loan application with identifier " + id + " cannot be modified in its current state.");
  }

}
