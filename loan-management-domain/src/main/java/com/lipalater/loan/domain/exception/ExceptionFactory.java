package com.lipalater.loan.domain.exception;

import com.lipalater.loan.dto.data.EntityName;
import jakarta.validation.ValidationException;

/**
 * @ Description   :  异常工厂实现
 * @ Author        :  da.xue
 * @ CreateDate    :  2020/04/11
 * @ Version       :  1.0
 */
public class ExceptionFactory {

  private ExceptionFactory() {
    throw new IllegalStateException("Utility class");
  }

  public static NotFoundException notFound(EntityName entityName, Object id) {
    return new NotFoundException(
        String.format("%s with id %s not found", entityName.getName(), id));
  }

  public static ValidationException validationFailed(String errorMessage) {
    return new ValidationException(errorMessage);
  }

  public static BizException bizException(String errorMessage) {
    return new BizException(errorMessage);
  }

  public static BizException bizException(String errorCode, String errorMessage) {
    return new BizException(errorCode, errorMessage);
  }

  public static SysException sysException(String errorMessage) {
    return new SysException(errorMessage);
  }

  public static SysException sysException(String errorCode, String errorMessage) {
    return new SysException(errorCode, errorMessage);
  }

  public static SysException sysException(String errorMessage, Throwable e) {
    return new SysException(errorMessage, e);
  }

  public static SysException sysException(String errorCode, String errorMessage, Throwable e) {
    return new SysException(errorCode, errorMessage, e);
  }

  public static void throwSysException(String errorMessage) {
    throw new SysException(errorMessage);
  }

  public static void conflict(EntityName entityName, String externalId) {
    throw new BizException(
        String.format("%s with externalId %s already exists", entityName.getName(), externalId));
  }
}
