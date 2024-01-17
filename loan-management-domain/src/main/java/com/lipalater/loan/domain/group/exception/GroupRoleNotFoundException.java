package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class GroupRoleNotFoundException extends BaseException {

    public GroupRoleNotFoundException(final Long id) {
        super("error.msg.group.role.id.invalid", "Group Role with identifier " + id + " does not exist");
    }

    public GroupRoleNotFoundException(Long id, EmptyResultDataAccessException e) {
        super("error.msg.group.role.id.invalid", "Group Role with identifier " + id + " does not exist", e);
    }
}
