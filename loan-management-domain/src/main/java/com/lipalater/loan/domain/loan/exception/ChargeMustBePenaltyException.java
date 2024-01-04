package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ChargeMustBePenaltyException extends BaseException {

  public ChargeMustBePenaltyException(final String name) {
    super("error.msg.charge.must.be.penalty", "Charge '" + name + "' is invalid.");
  }
}
