package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InvalidLoanTransactionTypeException extends BaseException {

  public InvalidLoanTransactionTypeException(final String action, final String postFix,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan." + action + "." + postFix, defaultUserMessage);
  }
}
