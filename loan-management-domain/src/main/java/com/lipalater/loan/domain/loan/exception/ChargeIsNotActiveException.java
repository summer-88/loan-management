package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ChargeIsNotActiveException extends BaseException {

  public ChargeIsNotActiveException(final Long id, final String name) {
    super("error.msg.charge.is.not.active",
        "Charge '" + name + "' with identifier " + id + " is not active");
  }
}
