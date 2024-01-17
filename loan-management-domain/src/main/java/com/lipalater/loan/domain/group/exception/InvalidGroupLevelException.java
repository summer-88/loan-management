package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * {@link RuntimeException} thrown when parent Group'd level is not equal to parent level of the
 * level id parameter
 */
public class InvalidGroupLevelException extends BaseException {

    public InvalidGroupLevelException(final String action, final String postFix, final String defaultUserMessage,
            final Object... defaultUserMessageArgs) {
        super("error.msg.group." + action + "." + postFix, defaultUserMessage);
    }

}
