package com.lipalater.loan.domain.loan.exception;


import com.lipalater.loan.domain.exception.BaseException;

public class SavingsAccountChargeWithoutMandatoryFieldException extends BaseException {

  public SavingsAccountChargeWithoutMandatoryFieldException(final String entity,
      final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + entity + "." + postFix + ".cannot.be.blank", defaultUserMessage);
  }

}
