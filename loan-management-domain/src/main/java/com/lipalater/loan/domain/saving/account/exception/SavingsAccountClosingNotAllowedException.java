package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class SavingsAccountClosingNotAllowedException extends BaseException {

    public SavingsAccountClosingNotAllowedException(final String entity, final String defaultUserMessage,
            final Object... defaultUserMessageArgs) {
        super("error.msg." + entity + ".saving.account.close.notallowed", defaultUserMessage);
    }

}
