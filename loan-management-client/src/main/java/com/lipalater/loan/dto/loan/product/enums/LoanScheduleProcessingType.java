package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LoanScheduleProcessingType {

  HORIZONTAL("Horizontal"), VERTICAL("Vertical");

  private final String humanReadableName;
}
