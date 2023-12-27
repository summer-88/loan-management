package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

@Getter
public enum FinancialActivityType {

  ASSET_TRANSFER(100, "assetTransfer", AccountType.ASSET), LIABILITY_TRANSFER(200,
      "liabilityTransfer",
      AccountType.LIABILITY), CASH_AT_MAINVAULT(101, "cashAtMainVault",
      AccountType.ASSET), CASH_AT_TELLER(102,
      "cashAtTeller", AccountType.ASSET), OPENING_BALANCES_TRANSFER_CONTRA(300,
      "openingBalancesTransferContra",
      AccountType.EQUITY), ASSET_FUND_SOURCE(103, "fundSource",
      AccountType.ASSET), PAYABLE_DIVIDENDS(201, "payableDividends", AccountType.LIABILITY);

  private final Integer value;
  private final String code;
  private final AccountType mappedGLAccountType;

  FinancialActivityType(final Integer value, final String code,
      final AccountType mappedGLAccountType) {
    this.value = value;
    this.code = code;
    this.mappedGLAccountType = mappedGLAccountType;
  }
}
