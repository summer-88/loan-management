package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when group resources are not found.
 */
public class GroupNotFoundException extends BaseException {

    public GroupNotFoundException(final Long id) {
        super("error.msg.group.id.invalid", "Group with identifier " + id + " does not exist");
    }

    public GroupNotFoundException(Long id, EmptyResultDataAccessException e) {
        super("error.msg.group.id.invalid", "Group with identifier " + id + " does not exist", e);
    }

}
