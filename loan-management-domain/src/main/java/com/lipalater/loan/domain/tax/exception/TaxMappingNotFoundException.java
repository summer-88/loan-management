package com.lipalater.loan.domain.tax.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * {@link RuntimeException} thrown when tax group mapping does not exist.
 */
public class TaxMappingNotFoundException extends BaseException {

  public TaxMappingNotFoundException(final Long id) {
    super("error.msg.tax.group.id.invalid",
        "Tax group mapping with identifier " + id + " does not exist");
  }

}
