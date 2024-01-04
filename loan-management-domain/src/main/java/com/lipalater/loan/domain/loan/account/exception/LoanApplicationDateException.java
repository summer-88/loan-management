package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanApplicationDateException extends BaseException {

  public LoanApplicationDateException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan.application." + postFix, defaultUserMessage);
  }

}
