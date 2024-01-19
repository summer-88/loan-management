package com.lipalater.loan.dto.loan.guarantor.enums;

import lombok.Getter;

@Getter
public enum GuarantorFundStatusType {

  INVALID(0, "guarantorFundStatusType.invalid"), //
  ACTIVE(100, "guarantorFundStatusType.active"), //
  COMPLETED(200, "guarantorFundStatusType.completed"), //
  WITHDRAWN(300, "guarantorFundStatusType.withdrawn"), //
  DELETED(400, "guarantorFundStatusType.deleted");

  private final Integer value;
  private final String code;

  public static GuarantorFundStatusType fromInt(final Integer type) {
    return switch (type) {
      case 100 -> ACTIVE;
      case 200 -> COMPLETED;
      case 300 -> WITHDRAWN;
      case 400 -> DELETED;
      default -> INVALID;
    };
  }

  GuarantorFundStatusType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public boolean hasStateOf(final GuarantorFundStatusType state) {
    return this.value.equals(state.getValue());
  }

  public boolean isActive() {
    return this.value.equals(GuarantorFundStatusType.ACTIVE.getValue());
  }

  public boolean isClosed() {
    return isWithdrawn() || isCompleted() || isDeleted();
  }

  public boolean isWithdrawn() {
    return this.value.equals(GuarantorFundStatusType.WITHDRAWN.getValue());
  }

  public boolean isCompleted() {
    return this.value.equals(GuarantorFundStatusType.COMPLETED.getValue());
  }

  public boolean isDeleted() {
    return this.value.equals(GuarantorFundStatusType.DELETED.getValue());
  }
}
