package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class SavingsProductNotFoundException extends BaseException {

    public SavingsProductNotFoundException(final Long id) {
        super("error.msg.savingproduct.id.invalid", "Saving product with identifier " + id + " does not exist");
    }

    public SavingsProductNotFoundException(Long id, EmptyResultDataAccessException e) {
        super("error.msg.savingproduct.id.invalid", "Saving product with identifier " + id + " does not exist", e);
    }
}
