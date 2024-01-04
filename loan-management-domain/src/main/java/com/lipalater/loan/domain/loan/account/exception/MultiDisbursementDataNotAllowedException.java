package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class MultiDisbursementDataNotAllowedException extends BaseException {

  public MultiDisbursementDataNotAllowedException(final String entity,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + entity + ".not.allowed", defaultUserMessage);
  }

}
