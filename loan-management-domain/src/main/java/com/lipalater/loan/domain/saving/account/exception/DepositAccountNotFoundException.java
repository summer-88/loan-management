package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import com.lipalater.loan.dto.saving.enums.DepositAccountType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.dao.EmptyResultDataAccessException;

public class DepositAccountNotFoundException extends BaseException {

    public DepositAccountNotFoundException(final DepositAccountType accountType, final Long id) {
        super("error.msg." + accountType.getCode().toLowerCase() + ".id.invalid",
                StringUtils.capitalize(accountType.toString().toLowerCase()) + " account with identifier " + id + " does not exist");
    }

    public DepositAccountNotFoundException(DepositAccountType accountType, Long id, EmptyResultDataAccessException e) {
        super("error.msg." + accountType.getCode().toLowerCase() + ".id.invalid",
                StringUtils.capitalize(accountType.toString().toLowerCase()) + " account with identifier " + id + " does not exist", e);
    }
}
