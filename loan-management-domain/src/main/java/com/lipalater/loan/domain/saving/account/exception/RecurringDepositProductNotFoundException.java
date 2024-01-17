package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class RecurringDepositProductNotFoundException extends BaseException {

    public RecurringDepositProductNotFoundException(final Long id) {
        super("error.msg.recurringdepositproduct.id.invalid", "Recurring deposit product with identifier " + id + " does not exist");
    }
}
