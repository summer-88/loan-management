package com.lipalater.loan.domain.accounting.model;


import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.dto.accounting.enums.AccountType;

public final class AccountEnumerations {

  private AccountEnumerations() {

  }

  public static EnumOptionData loanType(final Integer loanTypeId) {
    return loanType(AccountType.fromInt(loanTypeId));
  }

  public static EnumOptionData loanType(final String name) {
    return loanType(AccountType.fromName(name));
  }

  public static EnumOptionData loanType(final AccountType type) {
    new EnumOptionData(AccountType.INVALID.getValue().longValue(), AccountType.INVALID.getCode(),
        "Invalid");

    return switch (type) {
      case INVALID -> new EnumOptionData(AccountType.INVALID.getValue().longValue(),
          AccountType.INVALID.getCode(), "Invalid");
      case INDIVIDUAL -> new EnumOptionData(AccountType.INDIVIDUAL.getValue().longValue(),
          AccountType.INDIVIDUAL.getCode(),
          "Individual");
      case GROUP -> new EnumOptionData(AccountType.GROUP.getValue().longValue(),
          AccountType.GROUP.getCode(), "Group");
      case JLG ->
          new EnumOptionData(AccountType.JLG.getValue().longValue(), AccountType.JLG.getCode(),
              "JLG");
      case GLIM ->
          new EnumOptionData(AccountType.GLIM.getValue().longValue(), AccountType.GLIM.getCode(),
              "GLIM");
      case GSIM ->
          new EnumOptionData(AccountType.GSIM.getValue().longValue(), AccountType.GSIM.getCode(),
              "GSIM");
    };
  }

}
