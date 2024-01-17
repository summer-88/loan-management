package com.lipalater.loan.config;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.dto.shared.Response;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  @ExceptionHandler({BizException.class})
  public Response handleBizException(BizException e) {
    log.error("biz error:", e);
    return Response.buildFailure(e.getErrCode(), e.getMessage());
  }

  @ResponseStatus(HttpStatus.NOT_FOUND)
  @ExceptionHandler({NotFoundException.class})
  public Response handleNotFoundException(NotFoundException e) {
    log.error("no found error:", e);
    return Response.buildFailure(e.getErrCode(), e.getMessage());
  }

  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  @ExceptionHandler(AuthenticationException.class)
  public Response handleAuthenticationException(AuthenticationException e) {
    log.error("authentication error:", e);
    return Response.buildFailure(HttpStatus.UNAUTHORIZED.toString(), e.getMessage());
  }

  @ExceptionHandler({ConstraintViolationException.class})
  public Response handleConstraintViolationException(ConstraintViolationException e) {
    log.error("constraint violation error:", e);

    StringBuilder sb = new StringBuilder("constraint violation failure:");
    e.getConstraintViolations().forEach(c ->
        sb.append(c.getPropertyPath()).append("：").append(c.getMessage())
            .append(", ")
    );

    return Response.buildFailure(HttpStatus.BAD_REQUEST.toString(), sb.toString());
  }

  @ExceptionHandler(value = {MethodArgumentNotValidException.class, BindException.class})
  public Response onParamException(Exception e) {
    log.error("param error:", e);

    BindingResult bindingResult = null;
    if (e instanceof MethodArgumentNotValidException mavException) {
      bindingResult = mavException.getBindingResult();
    } else if (e instanceof BindException bindException) {
      bindingResult = bindException.getBindingResult();
    }
    StringBuilder sb = new StringBuilder("Parameter verification failure:");
    for (FieldError fieldError : bindingResult.getFieldErrors()) {
      sb.append(fieldError.getField()).append("：").append(fieldError.getDefaultMessage())
          .append(", ");
    }

    return Response.buildFailure(HttpStatus.BAD_REQUEST.toString(), sb.toString());
  }

  @ExceptionHandler({HttpMessageNotReadableException.class})
  public Response handleInvalidFormatException(HttpMessageNotReadableException e) {
    log.error("Incorrect request body content:", e);
    String errorMessage = e.getMessage();
    Throwable cause = e.getCause();
    if (cause instanceof InvalidFormatException invalidFormatException) {
      String fieldName = invalidFormatException.getPath().getFirst().getFieldName();
      String wrongValue = invalidFormatException.getValue().toString();
      String message = invalidFormatException.getMessage();

      errorMessage = String.format("Incorrect value for field '%s': '%s'. '%s'.",
          fieldName, wrongValue, message);
    }
    return Response.buildFailure(HttpStatus.BAD_REQUEST.toString(), errorMessage);
  }

  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  @ExceptionHandler({Exception.class})
  public Response handleException(Exception e) {
    log.error("internal error:", e);
    return Response.buildFailure(HttpStatus.INTERNAL_SERVER_ERROR.toString(), e.getMessage());
  }
}
