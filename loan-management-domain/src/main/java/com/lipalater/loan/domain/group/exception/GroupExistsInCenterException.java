package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class GroupExistsInCenterException extends BaseException {

    public GroupExistsInCenterException(final Long centerId, final Long groupId) {
        super("error.msg.group.is.already.member.of.center",
                "Group with identifier " + groupId + " is already exists in Center with identifier " + centerId);
    }

}
