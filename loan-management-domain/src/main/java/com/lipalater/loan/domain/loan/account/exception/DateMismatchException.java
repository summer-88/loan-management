package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.time.LocalDate;

public class DateMismatchException extends BaseException {

  public DateMismatchException(final LocalDate actualDisbursementDate,
      final LocalDate expectedDisbursedOnLocalDate) {
    super("error.msg.actual.disbursement.date.does.not.match.with.expected.disbursal.date",
        "Actual disbursement date  ("
            + actualDisbursementDate + ") " + "should be equal to Expected disbursal date ("
            + expectedDisbursedOnLocalDate + ")");
  }
}
