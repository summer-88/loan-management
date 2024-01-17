package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsAccountBlockedException extends BaseException {

    public SavingsAccountBlockedException(final Long accountId) {
        super("error.msg.saving.account.blocked.transaction.not.allowed",
                "Any transaction to " + accountId + " is not allowed, since the account is blocked");
    }
}
