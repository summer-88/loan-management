package com.lipalater.loan.domain.loan.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class SavingsAccountChargeNotFoundException extends BaseException {

  public SavingsAccountChargeNotFoundException(final Long id) {
    super("error.msg.savings.account.charge.id.invalid",
        "Savings Account charge with identifier " + id + " does not exist");
  }

  public SavingsAccountChargeNotFoundException(final Long id, final Long savingsAccountId) {
    super("error.msg.savings.account.charge.id.invalid.for.given.savings.account",
        "Savings Account charge with identifier " + id + " does not exist for Savings Account "
            + savingsAccountId);
  }

  public SavingsAccountChargeNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.savings.account.charge.id.invalid",
        "Savings Account charge with identifier " + id + " does not exist", e);
  }
}
