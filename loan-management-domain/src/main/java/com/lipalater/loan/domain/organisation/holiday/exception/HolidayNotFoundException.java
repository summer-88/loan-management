package com.lipalater.loan.domain.organisation.holiday.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when holiday resources are not found.
 */
public class HolidayNotFoundException extends BaseException {

  public HolidayNotFoundException(final Long id) {
    super("error.msg.holiday.id.invalid", "Holiday with identifier " + id + " does not exist");
  }

  public HolidayNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.holiday.id.invalid", "Holiday with identifier " + id + " does not exist", e);
  }
}
