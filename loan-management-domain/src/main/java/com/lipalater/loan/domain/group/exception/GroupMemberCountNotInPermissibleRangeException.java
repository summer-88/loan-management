package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class GroupMemberCountNotInPermissibleRangeException extends BaseException {

  public GroupMemberCountNotInPermissibleRangeException(final Long groupId,
      final Integer minClients, final Integer maxClients) {
    super("error.msg.group.members.count.must.be.in.permissible.range",
        "Number of members in the group with Id " + groupId + " should be between " + minClients
            + " and " + maxClients);
  }

}
