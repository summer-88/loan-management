package com.lipalater.loan.domain.organisation.holiday.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class HolidayDateException extends BaseException {

  public HolidayDateException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.holiday." + postFix, defaultUserMessage);
  }

}
