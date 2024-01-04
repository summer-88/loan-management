package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when loan resources are not found.
 */
public class LoanNotFoundException extends BaseException {

  public LoanNotFoundException(final Long id) {
    super("error.msg.loan.id.invalid", "Loan with identifier " + id + " does not exist");
  }

  public LoanNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.loan.id.invalid", "Loan with identifier " + id + " does not exist", e);
  }

  public LoanNotFoundException(String accountId) {
    super("error.msg.loan.account.id.invalid",
        "Loan with account ID " + accountId + " does not exist");
  }
}
