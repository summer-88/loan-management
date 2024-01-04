package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class ChargeNotFoundException extends BaseException {

  public ChargeNotFoundException(final Long id) {
    super("error.msg.charge.id.invalid", "Charge with identifier " + id + " does not exist");
  }

  public ChargeNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.charge.id.invalid", "Charge with identifier " + id + " does not exist", e);
  }
}
