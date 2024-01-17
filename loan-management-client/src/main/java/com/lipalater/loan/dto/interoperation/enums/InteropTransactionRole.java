package com.lipalater.loan.dto.interoperation.enums;


import com.lipalater.loan.dto.saving.enums.SavingsAccountTransactionType;

public enum InteropTransactionRole {

    PAYER, PAYEE,;

    public boolean isWithdraw() {
        return this == PAYER;
    }

    public SavingsAccountTransactionType getTransactionType() {
        return this == PAYER ? SavingsAccountTransactionType.WITHDRAWAL : SavingsAccountTransactionType.DEPOSIT;
    }
}
