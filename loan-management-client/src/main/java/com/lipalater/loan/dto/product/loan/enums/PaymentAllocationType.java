package com.lipalater.loan.dto.product.loan.enums;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PaymentAllocationType {

  PAST_DUE_PENALTY(DueType.PAST_DUE, AllocationType.PENALTY, "Past due penalty"), //
  PAST_DUE_FEE(DueType.PAST_DUE, AllocationType.FEE, "Past due fee"), //
  PAST_DUE_PRINCIPAL(DueType.PAST_DUE, AllocationType.PRINCIPAL, "Past due principal"), //
  PAST_DUE_INTEREST(DueType.PAST_DUE, AllocationType.INTEREST, "Past due interest"), //
  DUE_PENALTY(DueType.DUE, AllocationType.PENALTY, "Due penalty"), //
  DUE_FEE(DueType.DUE, AllocationType.FEE, "Due fee"), //
  DUE_PRINCIPAL(DueType.DUE, AllocationType.PRINCIPAL, "Due principal"), //
  DUE_INTEREST(DueType.DUE, AllocationType.INTEREST, "Due interest"), //
  IN_ADVANCE_PENALTY(DueType.IN_ADVANCE, AllocationType.PENALTY, "In advance penalty"), //
  IN_ADVANCE_FEE(DueType.IN_ADVANCE, AllocationType.FEE, "In advance fee"), //
  IN_ADVANCE_PRINCIPAL(DueType.IN_ADVANCE, AllocationType.PRINCIPAL, "In advance principal"), //
  IN_ADVANCE_INTEREST(DueType.IN_ADVANCE, AllocationType.INTEREST, "In advanced interest"); //

  private final DueType dueType;
  private final AllocationType allocationType;
  private final String humanReadableName;

}
