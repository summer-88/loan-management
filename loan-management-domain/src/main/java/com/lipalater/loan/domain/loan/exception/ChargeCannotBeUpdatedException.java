package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ChargeCannotBeUpdatedException extends BaseException {

  public ChargeCannotBeUpdatedException(final String globalisationMessageCode,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {

    super(globalisationMessageCode, defaultUserMessage);
  }

}
