package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class LoanChargeWaiveCannotBeReversedException extends BaseException {

  public LoanChargeWaiveCannotBeReversedException(final LoanChargeWaiveCannotUndoReason reason,
      final Long id) {
    super(reason.errorCode(), reason.errorMessage());
  }

  /*** enum of reasons of why Loan Charge waive cannot undo **/
  public enum LoanChargeWaiveCannotUndoReason {

    ALREADY_PAID, ALREADY_WAIVED, LOAN_INACTIVE, WAIVE_NOT_ALLOWED_FOR_CHARGE, NOT_WAIVED, ALREADY_REVERSED;

    public String errorMessage() {

      if (name().toString().equalsIgnoreCase("ALREADY_PAID")) {
        return "This loan charge has been completely paid";
      } else if (name().toString().equalsIgnoreCase("ALREADY_WAIVED")) {
        return "This loan charge has already been waived";
      } else if (name().toString().equalsIgnoreCase("LOAN_INACTIVE")) {
        return "This loan charge can be waived as the loan associated with it is currently inactive";
      } else if (name().toString().equalsIgnoreCase("WAIVE_NOT_ALLOWED_FOR_CHARGE")) {
        return "This loan charge can be waived";
      } else if (name().toString().equalsIgnoreCase("NOT_WAIVED")) {
        return "This loan charge waive cannot be reversed as this charge is not waived";
      } else if (name().toString().equalsIgnoreCase("ALREADY_REVERSED")) {
        return "This loan charge waive cannot be reversed as this transaction is not reversed";
      }

      return name().toString();
    }

    public String errorCode() {
      if (name().toString().equalsIgnoreCase("ALREADY_PAID")) {
        return "error.msg.loan.charge.already.paid";
      } else if (name().toString().equalsIgnoreCase("ALREADY_WAIVED")) {
        return "error.msg.loan.charge.already.waived";
      } else if (name().toString().equalsIgnoreCase("LOAN_INACTIVE")) {
        return "error.msg.loan.charge.associated.loan.inactive";
      } else if (name().toString().equalsIgnoreCase("WAIVE_NOT_ALLOWED_FOR_CHARGE")) {
        return "error.msg.loan.charge.waive.not.allowed";
      } else if (name().toString().equalsIgnoreCase("NOT_WAIVED")) {
        return "error.msg.loan.charge.waive.cannot.undo";
      } else if (name().toString().equalsIgnoreCase("ALREADY_REVERSED")) {
        return "error.msg.transaction.cannot.reverse";
      }
      return name().toString();
    }
  }

}
