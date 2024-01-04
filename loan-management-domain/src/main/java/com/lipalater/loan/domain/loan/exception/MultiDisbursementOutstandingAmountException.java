package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class MultiDisbursementOutstandingAmountException extends BaseException {

  public MultiDisbursementOutstandingAmountException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loanschedule.exceeding.max.outstanding.balance", defaultUserMessage);
  }

}
