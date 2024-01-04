package com.lipalater.loan.domain.calendar.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when Calendar resources are not found.
 */
public class CalendarDateException extends BaseException {

  public CalendarDateException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.calendar." + postFix, defaultUserMessage);
  }
}
