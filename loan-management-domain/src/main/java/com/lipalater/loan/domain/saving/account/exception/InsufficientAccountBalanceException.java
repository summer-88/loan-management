package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.math.BigDecimal;

/**
 * Thrown when an attempt is made to withdraw money that is greater than the account balance.
 */
public class InsufficientAccountBalanceException extends BaseException {

  public InsufficientAccountBalanceException(final String paramName,
      final BigDecimal accountBalance, final BigDecimal withdrawalFee,
      final BigDecimal transactionAmount) {
    super(withdrawalFee != null
            ? "error.msg.savingsaccount.transaction.insufficient.account.balance.withdraw"
            : "error.msg.savingsaccount.transaction.insufficient.account.balance",
        "Insufficient account balance.");
  }
}
