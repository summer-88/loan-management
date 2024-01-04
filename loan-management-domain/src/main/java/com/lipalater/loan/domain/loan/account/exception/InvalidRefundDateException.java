package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InvalidRefundDateException extends BaseException {

  public InvalidRefundDateException(final String refundDateAsString) {
    super("error.msg.loan.refund.failed",
        "The refund date`" + refundDateAsString + "`"
            + "` cannot be before the smallest repayment transaction date");
  }

  public InvalidRefundDateException(final String defaultUserMessage, final String entity,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan." + entity, defaultUserMessage);
  }
}
