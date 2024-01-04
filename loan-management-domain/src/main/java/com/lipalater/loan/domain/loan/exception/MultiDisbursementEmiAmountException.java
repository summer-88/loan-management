package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class MultiDisbursementEmiAmountException extends BaseException {

  public MultiDisbursementEmiAmountException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loanschedule.emi.amount.must.be.greter.than.interest", defaultUserMessage);
  }

}
