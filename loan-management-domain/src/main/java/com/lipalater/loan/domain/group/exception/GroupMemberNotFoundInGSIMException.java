package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class GroupMemberNotFoundInGSIMException extends BaseException {

  public GroupMemberNotFoundInGSIMException(final Long clientId) {
    super("error.msg.Group.member.not.found.in.linked.gsim",
        "The client with id `" + clientId + "` is not present in GSIM");
  }
}
