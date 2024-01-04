package com.lipalater.loan.domain.calendar.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when CalendarInstance resources are not found.
 */
public class CalendarInstanceNotFoundException extends BaseException {

  public CalendarInstanceNotFoundException(final Long id) {
    super("error.msg.calendar.instance.id.invalid",
        "Calendar Instance with identifier " + id + " does not exist");
  }

  public CalendarInstanceNotFoundException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.calendar.instance." + postFix, defaultUserMessage);
  }
}
