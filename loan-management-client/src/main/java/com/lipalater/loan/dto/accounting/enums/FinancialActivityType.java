package com.lipalater.loan.dto.accounting.enums;

import java.util.HashMap;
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

  public static final Map<FinancialActivityType, GLAccountType> financialActivityTypeAccountTypeMap;

  public static final Map<FinancialActivityType, Integer> financialActivityTypeCodeMap;

  public static final Map<Integer, FinancialActivityType> intToEnumMap = new HashMap<>();

  static {
    financialActivityTypeAccountTypeMap = Map.ofEntries(
        Map.entry(ASSET_TRANSFER, GLAccountType.ASSET),
        Map.entry(LIABILITY_TRANSFER, GLAccountType.LIABILITY),
        Map.entry(CASH_AT_MAINVAULT, GLAccountType.ASSET),
        Map.entry(CASH_AT_TELLER, GLAccountType.ASSET),
        Map.entry(OPENING_BALANCES_TRANSFER_CONTRA, GLAccountType.EQUITY),
        Map.entry(ASSET_FUND_SOURCE, GLAccountType.ASSET),
        Map.entry(PAYABLE_DIVIDENDS, GLAccountType.LIABILITY)
    );

    financialActivityTypeCodeMap = Map.ofEntries(
        Map.entry(ASSET_TRANSFER, 100),
        Map.entry(LIABILITY_TRANSFER, 200),
        Map.entry(CASH_AT_MAINVAULT, 101),
        Map.entry(CASH_AT_TELLER, 102),
        Map.entry(OPENING_BALANCES_TRANSFER_CONTRA, 300),
        Map.entry(ASSET_FUND_SOURCE, 103),
        Map.entry(PAYABLE_DIVIDENDS, 201)
    );

    for (FinancialActivityType type : FinancialActivityType.values()) {
      intToEnumMap.put(financialActivityTypeCodeMap.get(type), type);
    }
  }
}
