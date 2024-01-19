package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when group resources are not found.
 */
public class GroupLevelNotFoundException extends BaseException {

  public GroupLevelNotFoundException(final Long id) {
    super("error.msg.group.level.id.invalid",
        "Group level with identifier " + id + " does not exist");
  }

}
