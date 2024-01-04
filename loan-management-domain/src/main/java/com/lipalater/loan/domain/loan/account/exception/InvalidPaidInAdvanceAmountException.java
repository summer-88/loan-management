package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InvalidPaidInAdvanceAmountException extends BaseException {

  public InvalidPaidInAdvanceAmountException(final String refundAmountString) {
    super("error.msg.loan.refund.amount.invalid",
        "The refund amount `" + refundAmountString + "`"
            + "` is invalid or loan is not paid in advance.");
  }

}
