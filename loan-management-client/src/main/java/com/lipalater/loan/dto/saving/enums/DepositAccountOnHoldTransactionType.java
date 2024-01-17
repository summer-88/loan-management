package com.lipalater.loan.dto.saving.enums;

import lombok.Getter;

@Getter
public enum DepositAccountOnHoldTransactionType {

    INVALID(0, "deposutAccountOnHoldTransactionType.invalid"), //
    HOLD(1, "deposutAccountOnHoldTransactionType.hold"), //
    RELEASE(2, "deposutAccountOnHoldTransactionType.release");

    private final Integer value;
    private final String code;

    DepositAccountOnHoldTransactionType(final Integer value, final String code) {
        this.value = value;
        this.code = code;
    }

    public static DepositAccountOnHoldTransactionType fromInt(final Integer transactionType) {
       return switch (transactionType) {
            case 1 -> DepositAccountOnHoldTransactionType.HOLD;
            case 2 -> DepositAccountOnHoldTransactionType.RELEASE;
            default -> DepositAccountOnHoldTransactionType.INVALID;
        };
    }

    public boolean isHold() {
        return this.value.equals(DepositAccountOnHoldTransactionType.HOLD.getValue());
    }

    public boolean isRelease() {
        return this.value.equals(DepositAccountOnHoldTransactionType.RELEASE.getValue());
    }

}
