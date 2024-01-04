package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when loan transactions processing strategy resources are not
 * found.
 */
public class LoanTransactionProcessingStrategyNotFoundException extends BaseException {

  public LoanTransactionProcessingStrategyNotFoundException(final Long id) {
    super("error.msg.transactions.processing.strategy.id.invalid",
        "Loan transaction processing strategy with identifier " + id + " does not exist");
  }
}
