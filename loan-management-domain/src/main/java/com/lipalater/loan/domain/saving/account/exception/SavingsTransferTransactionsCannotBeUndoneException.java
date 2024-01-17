package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * {@link RuntimeException} thrown an action to transition a loan from one state to another violates
 * a domain rule.
 */
public class SavingsTransferTransactionsCannotBeUndoneException extends BaseException {

    public SavingsTransferTransactionsCannotBeUndoneException(final Long transactionId) {
        super("error.msg.savings.transfer.transactions.cannot.be.undone",
                "Transactions related to savings account transfers cannot be undone");
    }

}
