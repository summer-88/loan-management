package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

@Getter
public enum AccrualAccountsForLoan {

  FUND_SOURCE(1),
  LOAN_PORTFOLIO(2),
  INTEREST_ON_LOANS(3),
  INCOME_FROM_FEES(4),
  INCOME_FROM_PENALTIES(5), //
  LOSSES_WRITTEN_OFF(6),
  INTEREST_RECEIVABLE(7),
  FEES_RECEIVABLE(8),
  PENALTIES_RECEIVABLE(9), //
  TRANSFERS_SUSPENSE(10),
  OVERPAYMENT(11),
  INCOME_FROM_RECOVERY(12),
  GOODWILL_CREDIT(13);

  private final Integer value;

  AccrualAccountsForLoan(final Integer value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return name().replace("_", " ");
  }

  public static AccrualAccountsForLoan fromInt(final int i) {
    return switch (i) {
      case 1 -> FUND_SOURCE;
      case 2 -> LOAN_PORTFOLIO;
      case 3 -> INTEREST_ON_LOANS;
      case 4 -> INCOME_FROM_FEES;
      case 5 -> INCOME_FROM_PENALTIES;
      case 6 -> LOSSES_WRITTEN_OFF;
      case 7 -> INTEREST_RECEIVABLE;
      case 8 -> FEES_RECEIVABLE;
      case 9 -> PENALTIES_RECEIVABLE;
      case 10 -> TRANSFERS_SUSPENSE;
      case 11 -> OVERPAYMENT;
      case 12 -> INCOME_FROM_RECOVERY;
      case 13 -> GOODWILL_CREDIT;
      default -> throw new IllegalArgumentException("Invalid value for AccrualAccountsForLoan: " + i);
    };
  }

}
