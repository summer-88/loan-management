package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanChargeCannotBeAddedException extends BaseException {

  public LoanChargeCannotBeAddedException(final String entity, final String postFix,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + entity + ".cannot.be.added.as." + postFix, defaultUserMessage);
  }

}
