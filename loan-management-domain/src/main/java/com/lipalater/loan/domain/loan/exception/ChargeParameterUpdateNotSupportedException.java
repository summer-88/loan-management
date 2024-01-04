package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when Calendar resources are not found.
 */
public class ChargeParameterUpdateNotSupportedException extends BaseException {

  public ChargeParameterUpdateNotSupportedException(final String postFix,
      final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.charge.update.of." + postFix + ".is.not.supported", defaultUserMessage);
  }
}
