package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

@Getter
public enum JournalEntryType {

  CREDIT(1, "journalEntryType.credit"),
  DEBIT(2, "journalEntryType.debit");

  private final Integer value;
  private final String code;

  JournalEntryType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }


  public static JournalEntryType fromInt(final int i) {
    return switch (i) {
      case 1 -> JournalEntryType.CREDIT;
      case 2 -> JournalEntryType.DEBIT;
      default -> throw new IllegalArgumentException("Unexpected value: " + i);
    };
  }

  @Override
  public String toString() {
    return name();
  }

  public boolean isDebitType() {
    return this.value.equals(JournalEntryType.DEBIT.getValue());
  }

  public boolean isCreditType() {
    return this.value.equals(JournalEntryType.CREDIT.getValue());
  }

}
