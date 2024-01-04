package com.lipalater.loan.domain.exception;

import java.io.Serial;
import lombok.Getter;

/**
 * Base Exception is the parent of all exceptions
 *
 * @author Tony Xia
 */
@Getter
public abstract class BaseException extends RuntimeException {

  @Serial
  private static final long serialVersionUID = 5319618367824063398L;

  private final String errCode;

  protected BaseException(String errCode, String errMessage) {
    super(errMessage);
    this.errCode = errCode;
  }

  protected BaseException(String errCode, String errMessage, Throwable e) {
    super(errMessage, e);
    this.errCode = errCode;
  }

}
