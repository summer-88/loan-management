package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.time.LocalDate;

public class MinDaysBetweenDisbursalAndFirstRepaymentViolationException extends BaseException {

  public MinDaysBetweenDisbursalAndFirstRepaymentViolationException(final LocalDate disbursalDate,
      final LocalDate firstRepaymentDate,
      Integer minimumDaysBetweenDisbursalAndFirstRepayment) {
    super("error.msg.loan.days.between.first.repayment.and.disbursal.are.less.than.minimum.allowed",
        "Number of days between loan disbursal  (" + disbursalDate + ") and first repayment ("
            + firstRepaymentDate
            + ") can't be less than (" + minimumDaysBetweenDisbursalAndFirstRepayment + ").");
  }
}
