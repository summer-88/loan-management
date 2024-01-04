package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeDeleted extends
    BaseException {

  public LoanApplicationNotInSubmittedAndPendingApprovalStateCannotBeDeleted(final Long id) {
    super("error.msg.loan.cannot.delete.loan.in.its.present.state",
        "Loan with identifier " + id + " cannot be deleted in its current state.");
  }

}
