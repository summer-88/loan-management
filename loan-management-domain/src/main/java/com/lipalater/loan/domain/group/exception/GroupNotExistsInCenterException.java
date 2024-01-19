package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class GroupNotExistsInCenterException extends BaseException {

  public GroupNotExistsInCenterException(final Long groupId, final Long centerId) {
    super("error.msg.group.not.in.center",
        "Group with identifier " + groupId + " is not exists in Center with identifier "
            + centerId);
  }

}
