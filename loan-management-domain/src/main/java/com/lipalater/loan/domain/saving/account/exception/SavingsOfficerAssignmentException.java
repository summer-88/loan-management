package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsOfficerAssignmentException extends BaseException {

    public SavingsOfficerAssignmentException(final Long accountId, final Long fromSavingsOfficerId) {
        super("error.msg.savings.account.not.assigned.to.savings.officer", "Savings Account Identifier " + accountId
                + " is not assigned to Savings Officer with identifier " + fromSavingsOfficerId + ".");
    }
}
