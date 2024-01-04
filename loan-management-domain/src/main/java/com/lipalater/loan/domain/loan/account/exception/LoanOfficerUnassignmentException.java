package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanOfficerUnassignmentException extends BaseException {

  public LoanOfficerUnassignmentException(final Long loanId) {
    super("error.msg.loan.not.assigned.to.loan.officer",
        "Loan with identifier " + loanId + " is not assigned to any loan officer.");
  }
}
