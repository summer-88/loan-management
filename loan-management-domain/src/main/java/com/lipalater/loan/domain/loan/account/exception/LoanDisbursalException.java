package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanDisbursalException extends BaseException {

  public LoanDisbursalException(final String currentProduct, final String restrictedProduct) {
    super("error.msg.loan.disbursal.failed",
        "This loan could not be disbursed as `" + currentProduct + "` and `" + restrictedProduct
            + "` are not allowed to co-exist");
  }

  public LoanDisbursalException(final String defaultUserMessage, final String entity,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan." + entity, defaultUserMessage);
  }
}
