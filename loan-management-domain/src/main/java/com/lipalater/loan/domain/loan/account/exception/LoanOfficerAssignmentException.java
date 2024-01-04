package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.time.LocalDate;

public class LoanOfficerAssignmentException extends BaseException {

  public LoanOfficerAssignmentException(final Long loanId, final Long fromLoanOfficerId) {
    super("error.msg.loan.not.assigned.to.loan.officer",
        "Loan with identifier " + loanId + " is not assigned to Loan Officer with identifier "
            + fromLoanOfficerId + ".");
  }

  public LoanOfficerAssignmentException(final Long loanId, final LocalDate date) {
    super("error.msg.loan.assignment.date.is.before.last.assignment.date",
        "Loan with identifier " + loanId + " was already assigned before date " + date.toString());
  }
}
