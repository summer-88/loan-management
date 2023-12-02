package com.lipalater.loan.domain.loan.enums;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import java.util.Arrays;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum FutureInstallmentAllocationRule {

  NEXT_INSTALLMENT("Next installment"), //
  LAST_INSTALLMENT("Last installment"), //
  RE_AMORTIZATION("Re amortization"); //

  private final String humanReadableName;

  public static List<EnumOptionData> getValuesAsEnumOptionDataList() {
    return Arrays.stream(values())
        .map(v -> new EnumOptionData((long) (v.ordinal() + 1), v.name(), v.getHumanReadableName()))
        .toList();
  }
}
