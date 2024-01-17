package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsOfficerUnassignmentDateException extends BaseException {

    public SavingsOfficerUnassignmentDateException(final String postFix, final String defaultUserMessage,
            final Object... defaultUserMessageArgs) {
        super("error.msg.savings.savingsofficer.unassign.date." + postFix, defaultUserMessage);
    }
}
