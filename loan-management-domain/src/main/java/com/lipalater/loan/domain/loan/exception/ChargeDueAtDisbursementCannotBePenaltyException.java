package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ChargeDueAtDisbursementCannotBePenaltyException extends BaseException {

  public ChargeDueAtDisbursementCannotBePenaltyException(final String name) {
    super("error.msg.charge.due.at.disbursement.cannot.be.penalty",
        "Charge '" + name + "' is invalid.");
  }
}
