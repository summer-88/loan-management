package com.lipalater.loan.domain.organisation.workingdays.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when Calendar resources are not found.
 */
public class WorkingDaysNotFoundException extends BaseException {

  public WorkingDaysNotFoundException() {
    super("error.msg.working.days.not.configured",
        "Must configure the Working days for the organisation.");
  }

  public WorkingDaysNotFoundException(EmptyResultDataAccessException e) {
    super("error.msg.working.days.not.configured",
        "Must configure the Working days for the organisation.", e);
  }

}
