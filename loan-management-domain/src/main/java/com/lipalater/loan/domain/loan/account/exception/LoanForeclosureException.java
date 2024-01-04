package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanForeclosureException extends BaseException {

  public LoanForeclosureException(final String errorCode, final String errorMessage,
      final Object... defaultUserMessageArgs) {
    super(errorCode, errorMessage);
  }
}
