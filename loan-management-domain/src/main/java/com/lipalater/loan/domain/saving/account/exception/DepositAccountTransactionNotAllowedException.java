package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import com.lipalater.loan.domain.saving.service.SavingsEnumerations;
import com.lipalater.loan.dto.saving.enums.DepositAccountType;


/**
 * A {@link RuntimeException} thrown when deposit account transaction not allowed.
 */
public class DepositAccountTransactionNotAllowedException extends BaseException {

    public DepositAccountTransactionNotAllowedException(final Long accountId, final String action, final DepositAccountType type) {
        super("error.msg." + type.resourceName() + ".account.transaction." + action + ".notallowed",
                SavingsEnumerations.depositType(type).getValue() + "account " + action + " transaction not allowed with account identifier "
                        + accountId);
    }
}
