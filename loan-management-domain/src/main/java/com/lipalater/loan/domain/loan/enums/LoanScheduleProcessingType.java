package com.lipalater.loan.domain.loan.enums;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import java.util.Arrays;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LoanScheduleProcessingType {

  HORIZONTAL("Horizontal"), VERTICAL("Vertical");

  private final String humanReadableName;

  public static List<EnumOptionData> getValuesAsEnumOptionDataList() {
    return Arrays.stream(values())
        .map(v -> new EnumOptionData((long) (v.ordinal() + 1), v.name(), v.getHumanReadableName()))
        .toList();
  }

  public EnumOptionData asEnumOptionData() {
    return new EnumOptionData((long) this.ordinal(), this.name(), this.humanReadableName);
  }
}
