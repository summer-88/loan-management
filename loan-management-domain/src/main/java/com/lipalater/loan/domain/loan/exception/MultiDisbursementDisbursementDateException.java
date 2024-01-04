package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class MultiDisbursementDisbursementDateException extends BaseException {

  public MultiDisbursementDisbursementDateException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loanschedule.out.of.schedule.dusbursement.date", defaultUserMessage);
  }

}
