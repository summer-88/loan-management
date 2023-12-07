package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LoanScheduleType {

  CUMULATIVE("Cumulative"),
  PROGRESSIVE("Progressive");

  private final String humanReadableName;
}
