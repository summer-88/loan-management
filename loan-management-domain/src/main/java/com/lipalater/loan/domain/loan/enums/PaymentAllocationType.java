package com.lipalater.loan.domain.loan.enums;


import static com.lipalater.loan.domain.loan.enums.AllocationType.FEE;
import static com.lipalater.loan.domain.loan.enums.AllocationType.INTEREST;
import static com.lipalater.loan.domain.loan.enums.AllocationType.PENALTY;
import static com.lipalater.loan.domain.loan.enums.AllocationType.PRINCIPAL;
import static com.lipalater.loan.domain.loan.enums.DueType.DUE;
import static com.lipalater.loan.domain.loan.enums.DueType.IN_ADVANCE;
import static com.lipalater.loan.domain.loan.enums.DueType.PAST_DUE;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import java.util.Arrays;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PaymentAllocationType {

  PAST_DUE_PENALTY(PAST_DUE, PENALTY, "Past due penalty"), //
  PAST_DUE_FEE(PAST_DUE, FEE, "Past due fee"), //
  PAST_DUE_PRINCIPAL(PAST_DUE, PRINCIPAL, "Past due principal"), //
  PAST_DUE_INTEREST(PAST_DUE, INTEREST, "Past due interest"), //
  DUE_PENALTY(DUE, PENALTY, "Due penalty"), //
  DUE_FEE(DUE, FEE, "Due fee"), //
  DUE_PRINCIPAL(DUE, PRINCIPAL, "Due principal"), //
  DUE_INTEREST(DUE, INTEREST, "Due interest"), //
  IN_ADVANCE_PENALTY(IN_ADVANCE, PENALTY, "In advance penalty"), //
  IN_ADVANCE_FEE(IN_ADVANCE, FEE, "In advance fee"), //
  IN_ADVANCE_PRINCIPAL(IN_ADVANCE, PRINCIPAL, "In advance principal"), //
  IN_ADVANCE_INTEREST(IN_ADVANCE, INTEREST, "In advanced interest"); //

  private final DueType dueType;
  private final AllocationType allocationType;
  private final String humanReadableName;

  public static List<EnumOptionData> getValuesAsEnumOptionDataList() {
    return Arrays.stream(values())
        .map(v -> new EnumOptionData((long) (v.ordinal() + 1), v.name(), v.getHumanReadableName()))
        .toList();
  }

}
