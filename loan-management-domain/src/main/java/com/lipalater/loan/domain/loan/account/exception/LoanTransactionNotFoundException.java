package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when loan resources are not found.
 */
public class LoanTransactionNotFoundException extends BaseException {

  public LoanTransactionNotFoundException(final Long id) {
    super("error.msg.loan.id.invalid", "Transaction with identifier " + id + " does not exist");
  }

  public LoanTransactionNotFoundException(final Long id, final Long loanId) {
    super("error.msg.loan.id.invalid",
        "Transaction with identifier " + id + " does not exist for loan with identifier " + loanId
            + ".");
  }

  public LoanTransactionNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.loan.id.invalid", "Transaction with identifier " + id + " does not exist", e);
  }
}
