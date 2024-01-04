package com.lipalater.loan.domain.calendar.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when Calendar resources are not found.
 */
public class CalendarNotFoundException extends BaseException {

  public CalendarNotFoundException(final Long id) {
    super("error.msg.calendar.id.invalid", "Calendar with identifier " + id + " does not exist");
  }

  public CalendarNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.calendar.id.invalid", "Calendar with identifier " + id + " does not exist", e);
  }
}
