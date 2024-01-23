package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when group resources are not found.
 */
public class GroupHasNoStaffException extends BaseException {

  public GroupHasNoStaffException(final Long groupId) {
    super("error.msg.group.has.no.staff",
        "Group with identifier " + groupId + " does not have staff");
  }

}
