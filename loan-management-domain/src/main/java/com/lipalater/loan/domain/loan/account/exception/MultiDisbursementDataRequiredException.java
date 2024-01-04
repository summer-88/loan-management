package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class MultiDisbursementDataRequiredException extends BaseException {

  public MultiDisbursementDataRequiredException(final String entity,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + entity + ".required", defaultUserMessage);
  }

}
