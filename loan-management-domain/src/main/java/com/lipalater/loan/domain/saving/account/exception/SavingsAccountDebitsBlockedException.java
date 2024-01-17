package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsAccountDebitsBlockedException extends BaseException {

    public SavingsAccountDebitsBlockedException(final Long accountId) {
        super("error.msg.savings.account.debit.transaction.not.allowed",
                "Any debit transactions from " + accountId + " is not allowed, since the account is blocked for debits");
    }

}
