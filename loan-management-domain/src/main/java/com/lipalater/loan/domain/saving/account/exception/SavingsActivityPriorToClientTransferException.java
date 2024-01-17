package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * {@link RuntimeException} thrown an action to transition a loan from one state to another violates
 * a domain rule.
 */
public class SavingsActivityPriorToClientTransferException extends BaseException {

    public SavingsActivityPriorToClientTransferException(final String action, final Object... defaultUserMessageArgs) {
        super("error.msg.savings." + action + "." + "not.permitted.before.client.transfer.date",
                "Transactions on savings account prior to the customer joining date are not permitted");
    }

}
