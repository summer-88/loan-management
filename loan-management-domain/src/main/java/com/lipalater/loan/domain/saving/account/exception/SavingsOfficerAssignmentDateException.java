package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsOfficerAssignmentDateException extends BaseException {

    public SavingsOfficerAssignmentDateException(final String postFix, final String defaultUserMessage,
            final Object... defaultUserMessageArgs) {
        super("error.msg.savings.assignment.date." + postFix, defaultUserMessage);
    }

}
