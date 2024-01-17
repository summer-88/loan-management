package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

/**
 * A {@link RuntimeException} thrown when group resources are not found.
 */
public class CenterNotFoundException extends BaseException {

    public CenterNotFoundException(final Long id) {
        super("error.msg.center.id.invalid", "Center with identifier " + id + " does not exist");
    }

    public CenterNotFoundException(Long id, EmptyResultDataAccessException e) {
        super("error.msg.center.id.invalid", "Center with identifier " + id + " does not exist", e);
    }

}
