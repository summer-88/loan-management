package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsOfficerUnassignmentException extends BaseException {

    public SavingsOfficerUnassignmentException(final Long accountId) {
        super("error.msg.savings.account.not.assigned.to.savings.officer",
                "Savings Account Identifier" + accountId + " is not assigned to any savings officer.");
    }
}
