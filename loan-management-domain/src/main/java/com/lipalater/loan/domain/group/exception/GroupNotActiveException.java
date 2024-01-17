package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class GroupNotActiveException extends BaseException {

    public GroupNotActiveException(final Long groupId) {
        super("error.msg.group.not.active.exception", "The Group with id `" + groupId + "` is not active");
    }

}
