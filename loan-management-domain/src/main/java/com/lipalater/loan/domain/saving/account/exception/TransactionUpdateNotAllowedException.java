package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when update not allowed.
 */
public class TransactionUpdateNotAllowedException extends BaseException {

    public TransactionUpdateNotAllowedException(final Long savingsId, final Long transactionId) {
        super("error.msg.saving.account.transaction.update.notallowed",
                "Savings Account transaction update not allowed with savings identifier " + savingsId + " and transaction identifier "
                        + transactionId);
    }
}
