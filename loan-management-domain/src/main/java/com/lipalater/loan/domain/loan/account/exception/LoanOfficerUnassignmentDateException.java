package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanOfficerUnassignmentDateException extends BaseException {

  public LoanOfficerUnassignmentDateException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan.loanofficer.unassign.date." + postFix, defaultUserMessage);
  }
}
