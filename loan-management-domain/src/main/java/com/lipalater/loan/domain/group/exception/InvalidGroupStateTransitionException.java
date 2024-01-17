package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class InvalidGroupStateTransitionException extends BaseException {

    public InvalidGroupStateTransitionException(final String levelName, final String action, final String postFix,
            final String defaultUserMessage, final Object... defaultUserMessageArgs) {
        super("error.msg." + levelName + "." + action + "." + postFix, defaultUserMessage);
    }

}
