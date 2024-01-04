package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsAccountChargeCannotBeWaivedException extends BaseException {

  public SavingsAccountChargeCannotBeWaivedException(
      final SavingsAccountChargeCannotBeWaivedReason reason,
      final Long savingsAccountChargeId) {
    super(reason.errorCode(), reason.errorMessage());
  }

  /*** enum of reasons of why Savings Account Charge cannot be waived **/
  public enum SavingsAccountChargeCannotBeWaivedReason {

    ALREADY_PAID, ALREADY_WAIVED, SAVINGS_ACCOUNT_NOT_ACTIVE, SAVINGS_ACCOUNT_CLOSED;

    public String errorMessage() {
      if (name().toString().equalsIgnoreCase("ALREADY_PAID")) {
        return "This savings account charge has been completely paid";
      } else if (name().toString().equalsIgnoreCase("ALREADY_WAIVED")) {
        return "This savings account charge has already been waived";
      } else if (name().toString().equalsIgnoreCase("SAVINGS_ACCOUNT_NOT_ACTIVE")) {
        return "This savings account charge cannot be waived as the Savings account associated with it is not active";
      } else if (name().toString().equalsIgnoreCase("SAVINGS_ACCOUNT_CLOSED")) {
        return "This savings account charge cannot be waived as the Savings account associated with it is closed";
      }
      return name().toString();
    }

    public String errorCode() {
      if (name().toString().equalsIgnoreCase("ALREADY_PAID")) {
        return "error.msg.savings.account.charge.already.paid";
      } else if (name().toString().equalsIgnoreCase("ALREADY_WAIVED")) {
        return "error.msg.savings.account.charge.already.waived";
      } else if (name().toString().equalsIgnoreCase("SAVINGS_ACCOUNT_NOT_ACTIVE")) {
        return "error.msg.savings.account.charge.associated.savings.account.not.active";
      } else if (name().toString().equalsIgnoreCase("SAVINGS_ACCOUNT_CLOSED")) {
        return "error.msg.savings.account.charge.associated.savings.account.closed";
      }
      return name().toString();
    }
  }
}
