package com.lipalater.loan.app.command.exception;

import java.io.Serial;
import lombok.Getter;

/**
 * A {@link RuntimeException} that is thrown in the case where an invalid or unknown command is attempted to be
 * processed by platform.
 */
@Getter
public class UnsupportedCommandException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -1951897354559845352L;

    private final String unsupportedCommandName;

    public UnsupportedCommandException(final String unsupportedCommandName) {
        this.unsupportedCommandName = unsupportedCommandName;
    }

}
