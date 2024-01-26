package com.lipalater.loan.domain.tax.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.io.Serial;

public class TaxGroupNotFoundException extends BaseException {

  @Serial
  private static final long serialVersionUID = -8240291273902028381L;

  public TaxGroupNotFoundException(final Long id) {
    super("error.msg.tax.group.id.invalid", "tax group with identifier " + id + " does not exist");
  }
}
