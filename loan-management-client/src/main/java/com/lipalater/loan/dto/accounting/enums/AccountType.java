package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

/**
 * Enum representation of account types .
 */
@Getter
public enum AccountType {

  INVALID(0, "accountType.invalid"), //
  INDIVIDUAL(1, "accountType.individual"), //
  GROUP(2, "accountType.group"), //
  JLG(3, "accountType.jlg"), // JLG account given in group context
  GLIM(4, "accountType.glim"),
  GSIM(5, "accountType.gsim");

  private final Integer value;
  private final String code;

  AccountType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static AccountType fromInt(final Integer accountTypeValue) {
    return switch (accountTypeValue) {
      case 1 -> AccountType.INDIVIDUAL;
      case 2 -> AccountType.GROUP;
      case 3 -> AccountType.JLG;
      case 4 -> AccountType.GLIM;
      case 5 -> AccountType.GSIM;
      default -> AccountType.INVALID;
    };
  }

  public static AccountType fromName(final String name) {
    AccountType accountType = AccountType.INVALID;
    for (final AccountType type : AccountType.values()) {
      if (type.getName().equals(name)) {
        accountType = type;
        break;
      }
    }
    return accountType;
  }

  public String getName() {
    return name().toLowerCase();
  }

  public boolean isInvalid() {
    return this.value.equals(AccountType.INVALID.getValue());
  }

  public boolean isIndividualAccount() {
    return this.value.equals(AccountType.INDIVIDUAL.getValue());
  }

  public boolean isGroupAccount() {
    return this.value.equals(AccountType.GROUP.getValue());
  }

  public boolean isJLGAccount() {
    return this.value.equals(AccountType.JLG.getValue());
  }

  public boolean isGLIMAccount() {
    return this.value.equals(AccountType.GLIM.getValue());
  }

  public boolean isGSIMAccount() {
    return this.value.equals(AccountType.GSIM.getValue());
  }
}
