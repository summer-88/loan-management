package com.lipalater.loan.domain.tax.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class TaxComponentNotFoundException extends BaseException {

  public TaxComponentNotFoundException(final Long id) {
    super("error.msg.tax.component.id.invalid",
        "tax component with identifier " + id + " does not exist");
  }
}
