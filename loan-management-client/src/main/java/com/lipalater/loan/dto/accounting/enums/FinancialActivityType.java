package com.lipalater.loan.dto.accounting.enums;

import java.util.Map;
import lombok.Getter;

@Getter
public enum FinancialActivityType {

  ASSET_TRANSFER,
  LIABILITY_TRANSFER,
  CASH_AT_MAINVAULT,
  CASH_AT_TELLER,
  OPENING_BALANCES_TRANSFER_CONTRA,
  ASSET_FUND_SOURCE,
  PAYABLE_DIVIDENDS;

  public static final Map<FinancialActivityType, AccountType> financialActivityTypeAccountTypeMap;

  static {
    financialActivityTypeAccountTypeMap = Map.ofEntries(
        Map.entry(ASSET_TRANSFER, AccountType.ASSET),
        Map.entry(LIABILITY_TRANSFER, AccountType.LIABILITY),
        Map.entry(CASH_AT_MAINVAULT, AccountType.ASSET),
        Map.entry(CASH_AT_TELLER, AccountType.ASSET),
        Map.entry(OPENING_BALANCES_TRANSFER_CONTRA, AccountType.EQUITY),
        Map.entry(ASSET_FUND_SOURCE, AccountType.ASSET),
        Map.entry(PAYABLE_DIVIDENDS, AccountType.LIABILITY)
    );
  }
}
