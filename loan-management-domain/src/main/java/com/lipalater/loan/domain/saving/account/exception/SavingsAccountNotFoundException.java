package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class SavingsAccountNotFoundException extends BaseException {

  public SavingsAccountNotFoundException(final Long id) {
    super("error.msg.saving.account.id.invalid",
        "Savings account with identifier " + id + " does not exist");
  }

  public SavingsAccountNotFoundException(final String externalId) {
    super("error.msg.saving.account.id.invalid",
        "Savings account with external identifier " + externalId + " does not exist");
  }

  public SavingsAccountNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.saving.account.id.invalid",
        "Savings account with identifier " + id + " does not exist", e);
  }
}
