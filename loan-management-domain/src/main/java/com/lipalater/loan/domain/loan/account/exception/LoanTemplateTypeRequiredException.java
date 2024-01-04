package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanTemplateTypeRequiredException extends BaseException {

  public LoanTemplateTypeRequiredException(final String defaultUserMessage) {
    super("error.msg.loan.template.type.required", defaultUserMessage);
  }
}
