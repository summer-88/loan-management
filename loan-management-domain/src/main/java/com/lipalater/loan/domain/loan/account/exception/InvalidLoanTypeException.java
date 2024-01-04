package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InvalidLoanTypeException extends BaseException {

  public InvalidLoanTypeException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan.type.invalid", defaultUserMessage);
  }
}
