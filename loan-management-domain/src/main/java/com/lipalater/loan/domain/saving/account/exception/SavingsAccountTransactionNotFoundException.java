package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsAccountTransactionNotFoundException extends BaseException {

  public SavingsAccountTransactionNotFoundException(final Long savingsId,
      final Long transactionId) {
    super("error.msg.saving.account.transaction.id.invalid",
        "Savings account with savings identifier " + savingsId + " and transaction identifier "
            + transactionId + " does not exist");
  }

}
