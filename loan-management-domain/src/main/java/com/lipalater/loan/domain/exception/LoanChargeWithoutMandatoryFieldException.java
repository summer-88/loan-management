package com.lipalater.loan.domain.exception;

import java.io.Serial;

public class LoanChargeWithoutMandatoryFieldException extends BaseException {

  @Serial
  private static final long serialVersionUID = -7240649464983328151L;

  public LoanChargeWithoutMandatoryFieldException(final String entity, final String postFix,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + entity + "." + postFix + ".cannot.be.blank", defaultUserMessage);
  }

}
