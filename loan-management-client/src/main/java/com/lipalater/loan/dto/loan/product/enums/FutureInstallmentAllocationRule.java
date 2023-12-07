package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum FutureInstallmentAllocationRule {

  NEXT_INSTALLMENT("Next installment"), //
  LAST_INSTALLMENT("Last installment"), //
  RE_AMORTIZATION("Re amortization"); //

  private final String humanReadableName;

}
