package com.lipalater.loan.domain.loan.exception;


import com.lipalater.loan.domain.exception.BaseException;

public class ChargeCannotBeAppliedToException extends BaseException {

  public ChargeCannotBeAppliedToException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {

    super("error.msg.charge.cannot.be.applied.to" + postFix, defaultUserMessage);
  }

}
