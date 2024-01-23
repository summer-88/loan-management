package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LoanScheduleProcessingType {

  HORIZONTAL("Horizontal"), VERTICAL("Vertical");

  private final String humanReadableName;
}
