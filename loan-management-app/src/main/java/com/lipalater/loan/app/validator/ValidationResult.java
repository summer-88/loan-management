package com.lipalater.loan.app.validator;

import lombok.Getter;

@Getter
public class ValidationResult {

  private final boolean pass;

  private final String message;

  private ValidationResult(boolean pass, String message) {
    this.pass = pass;
    this.message = message;
  }

  public static ValidationResult pass() {
    return new ValidationResult(true, "Validation successful");
  }

  public static ValidationResult fail(String message) {
    return new ValidationResult(false, message);
  }

}
