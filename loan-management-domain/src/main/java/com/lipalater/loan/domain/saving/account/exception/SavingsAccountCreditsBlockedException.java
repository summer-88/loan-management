package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.io.Serial;

public class SavingsAccountCreditsBlockedException extends BaseException {

  @Serial
  private static final long serialVersionUID = -2359603466102534838L;

  public SavingsAccountCreditsBlockedException(final Long accountId) {
    super("error.msg.savings.account.credit.transaction.not.allowed",
        "Any Credit transactions to " + accountId
            + " is not allowed, since the account is blocked for credits");
  }
}
