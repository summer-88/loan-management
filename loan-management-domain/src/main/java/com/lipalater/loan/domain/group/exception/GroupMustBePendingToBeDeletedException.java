package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when attempting to delete groups.
 */
public class GroupMustBePendingToBeDeletedException extends BaseException {

    public GroupMustBePendingToBeDeletedException(final Long id) {
        super("error.msg.group.cannot.be.deleted", "Group with identifier " + id + " cannot be deleted as it is not in `Pending` state.");
    }
}
