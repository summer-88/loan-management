package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InvalidLoanStateTransitionException extends BaseException {

  public InvalidLoanStateTransitionException(final String action, final String postFix,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan." + action + "." + postFix, defaultUserMessage);
  }
}
