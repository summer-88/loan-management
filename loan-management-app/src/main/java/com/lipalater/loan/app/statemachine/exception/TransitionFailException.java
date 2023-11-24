package com.lipalater.loan.app.statemachine.exception;

import java.io.Serial;

public class TransitionFailException extends RuntimeException {

  @Serial
  private static final long serialVersionUID = -5365876779700914491L;

  public TransitionFailException(String errMsg) {
    super(errMsg);
  }
}
