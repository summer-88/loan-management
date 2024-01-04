package com.lipalater.loan.domain.loan.account.exception;


import com.lipalater.loan.domain.exception.BaseException;

public class LoanMultiDisbursementException extends BaseException {

  public LoanMultiDisbursementException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + defaultUserMessage, defaultUserMessage);
  }

}
