package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class CenterNotActiveException extends BaseException {

    public CenterNotActiveException(final Long centerId) {
        super("error.msg.center.not.active.exception", "The Center with id `" + centerId + "` is not active");
    }

}
