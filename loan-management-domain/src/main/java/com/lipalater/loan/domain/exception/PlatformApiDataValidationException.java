package com.lipalater.loan.domain.exception;

import com.lipalater.loan.domain.common.model.ApiParameterError;
import java.util.List;


/**
 * Exception thrown when problem with an API request to the platform.
 */
public class PlatformApiDataValidationException extends BaseException {

  private final List<ApiParameterError> errors;

  public PlatformApiDataValidationException(List<ApiParameterError> errors) {
    super("validation.msg.validation.errors.exist", "Validation errors exist.");
    this.errors = errors;
  }

  public PlatformApiDataValidationException(final List<ApiParameterError> errors, Throwable cause) {
    super("validation.msg.validation.errors.exist", "Validation errors exist.", cause);
    this.errors = errors;
  }

  public PlatformApiDataValidationException(String globalisationMessageCode,
      String defaultUserMessage, List<ApiParameterError> errors) {
    super(globalisationMessageCode, defaultUserMessage);
    this.errors = errors;
  }

  public PlatformApiDataValidationException(String globalisationMessageCode,
      String defaultUserMessage, List<ApiParameterError> errors,
      Throwable cause) {
    super(globalisationMessageCode, defaultUserMessage, cause);
    this.errors = errors;
  }

  public List<ApiParameterError> getErrors() {
    return this.errors;
  }

  @Override
  public String toString() {
    return "PlatformApiDataValidationException{" + "errors=" + errors + '}';
  }
}
