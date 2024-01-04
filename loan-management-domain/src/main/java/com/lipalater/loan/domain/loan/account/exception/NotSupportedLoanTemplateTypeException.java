package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class NotSupportedLoanTemplateTypeException extends BaseException {

  public NotSupportedLoanTemplateTypeException(final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan.template.type.not.supported", defaultUserMessage);
  }
}
