package com.lipalater.loan.dto.saving.enums;

import lombok.Getter;

/**
 *
 */
@Getter
public enum SavingsEvent {

    SAVINGS_APPLICATION_REJECTED("application.rejected"), //
    SAVINGS_APPLICATION_WITHDRAWAL_BY_CUSTOMER("application.withdrawal"), //
    SAVINGS_APPLICATION_APPROVED("application.approval"), //
    SAVINGS_APPLICATION_APPROVAL_UNDO("application.approval.undo"), //
    SAVINGS_ACTIVATE("activate"), //
    SAVINGS_DEPOSIT("deposit"), //
    SAVINGS_WITHDRAWAL("withdraw"), //
    SAVINGS_POST_INTEREST("interest.post"), //
    SAVINGS_UNDO_TRANSACTION("transaction.undo"), //
    SAVINGS_ADJUST_TRANSACTION("transaction.adjust"), //
    SAVINGS_APPLY_CHARGE("charge.apply"), //
    SAVINGS_WAIVE_CHARGE("charge.waive"), //
    SAVINGS_PAY_CHARGE("charge.pay"), //
    SAVINGS_CLOSE_ACCOUNT("account.close");

    private final String value;

    SavingsEvent(final String value) {
        this.value = value;
    }
}
