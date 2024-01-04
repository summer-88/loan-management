package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class UndoLastTrancheDisbursementException extends BaseException {

  public UndoLastTrancheDisbursementException(final Object... defaultUserMessageArgs) {
    super("error.msg.cannot.undo.last.disbursal.after.repayments or waivers",
        " Cannot undo last disbursement after repayments or waivers.");

  }

}
