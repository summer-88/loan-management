package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanRepaymentScheduleNotFoundException extends BaseException {

  public LoanRepaymentScheduleNotFoundException(final Integer id) {
    super("error.msg.loan.repayment.installment.id.invalid",
        "Loan repayment with installment identifier " + id + " does not exist");
  }

  public LoanRepaymentScheduleNotFoundException(final Long id) {
    super("error.msg.loan.repayment.id.invalid",
        "Loan repayment with identifier " + id + " does not exist");
  }

  public LoanRepaymentScheduleNotFoundException(final Long id, final Integer loan) {
    super("error.msg.loan.id" + id + ".not.contains.repayment.schedule",
        "Loan does not have repayment scheduled");
  }

}
