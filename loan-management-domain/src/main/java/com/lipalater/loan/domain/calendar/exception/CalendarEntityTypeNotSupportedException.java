package com.lipalater.loan.domain.calendar.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class CalendarEntityTypeNotSupportedException extends BaseException {

  public CalendarEntityTypeNotSupportedException(final String resource) {
    super("calendar.entitytype.not.supported", "Calendar does not support resource " + resource);
  }

}
