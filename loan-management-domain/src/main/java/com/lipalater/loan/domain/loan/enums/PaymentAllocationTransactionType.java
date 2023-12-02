package com.lipalater.loan.domain.loan.enums;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import java.util.Arrays;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;


@Getter
@RequiredArgsConstructor
public enum PaymentAllocationTransactionType {

  DEFAULT(null, "Default"), //
  REPAYMENT(LoanTransactionType.REPAYMENT, "Repayment"), //
  DOWN_PAYMENT(LoanTransactionType.DOWN_PAYMENT, "Down payment"), //
  MERCHANT_ISSUED_REFUND(LoanTransactionType.MERCHANT_ISSUED_REFUND, "Merchant issued refund"), //
  PAYOUT_REFUND(LoanTransactionType.PAYOUT_REFUND, "Payout refund"), //
  GOODWILL_CREDIT(LoanTransactionType.GOODWILL_CREDIT, "Goodwill credit"), //
  CHARGE_REFUND(LoanTransactionType.CHARGE_REFUND, "Charge refund"), //
  CHARGE_ADJUSTMENT(LoanTransactionType.CHARGE_ADJUSTMENT, "Charge adjustment"), //
  WAIVE_INTEREST(LoanTransactionType.WAIVE_INTEREST, "Waive interest"), //
  CHARGE_PAYMENT(LoanTransactionType.CHARGE_PAYMENT, "Charge payment"), //
  REFUND_FOR_ACTIVE_LOAN(LoanTransactionType.REFUND_FOR_ACTIVE_LOAN, "Refund for active loan");

  private final LoanTransactionType loanTransactionType;
  private final String humanReadableName;

  public static List<EnumOptionData> getValuesAsEnumOptionDataList() {
    return Arrays.stream(values())
        .map(v -> new EnumOptionData((long) (v.ordinal() + 1), v.name(), v.getHumanReadableName()))
        .toList();
  }
}
