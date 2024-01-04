package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InstallmentNotFoundException extends BaseException {

  public InstallmentNotFoundException(final Long id) {
    super("error.msg.transaction.id.invalid",
        "Transaction with identifier " + id + " does not contain any installment");
  }
}
