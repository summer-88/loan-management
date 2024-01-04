package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ExceedingTrancheCountException extends BaseException {

  public ExceedingTrancheCountException(final String entity, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg." + entity + ".exceeding.max.tranche.count", defaultUserMessage);
  }

}
