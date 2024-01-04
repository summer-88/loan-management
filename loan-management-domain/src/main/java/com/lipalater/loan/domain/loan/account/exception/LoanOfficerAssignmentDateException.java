package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanOfficerAssignmentDateException extends BaseException {

  public LoanOfficerAssignmentDateException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan.assignment.date." + postFix, defaultUserMessage);
  }

}
