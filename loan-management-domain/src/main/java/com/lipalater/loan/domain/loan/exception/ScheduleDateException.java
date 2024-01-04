package com.lipalater.loan.domain.loan.exception;


import com.lipalater.loan.domain.exception.BaseException;

public class ScheduleDateException extends BaseException {

  public ScheduleDateException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loanschedule.schedule.due.date.not.valid", defaultUserMessage);
  }

}
