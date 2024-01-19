package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.time.LocalDate;

public class TransactionBeforePivotDateNotAllowed extends BaseException {

  public TransactionBeforePivotDateNotAllowed(final LocalDate date,
      final LocalDate interestPostingDate) {
    super("error.msg.savings.transaction.is.not.allowed",
        "Savings Account transaction date " + date
            + " should be after the last interest posting date " + interestPostingDate);
  }
}
