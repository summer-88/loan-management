package com.lipalater.loan.app.statemachine.exception;

import java.io.Serial;

/**
 * StateMachineException
 */
public class StateMachineException extends RuntimeException {

  @Serial
  private static final long serialVersionUID = 1441718212334434773L;

  public StateMachineException(String message) {
    super(message);
  }
}
