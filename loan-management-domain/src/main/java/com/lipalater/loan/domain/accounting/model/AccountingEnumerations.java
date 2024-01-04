package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.dto.loan.product.enums.AccountingRuleType;
import java.util.ArrayList;
import java.util.List;


public final class AccountingEnumerations {

  private AccountingEnumerations() {

  }

  public static EnumOptionData gLAccountType(final int id) {
    return gLAccountType(GLAccountType.fromInt(id));
  }

  public static EnumOptionData gLAccountType(final GLAccountType accountType) {
    final EnumOptionData optionData = new EnumOptionData(accountType.getValue().longValue(),
        accountType.getCode(),
        accountType.toString());
    return optionData;
  }

  public static List<EnumOptionData> gLAccountType(final GLAccountType[] accountTypes) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final GLAccountType accountType : accountTypes) {
      optionData.add(gLAccountType(accountType));
    }
    return optionData;
  }

  public static EnumOptionData gLAccountUsage(final int id) {
    return gLAccountUsage(GLAccountUsage.fromInt(id));
  }

  public static EnumOptionData gLAccountUsage(final GLAccountUsage accountUsage) {
    final EnumOptionData optionData = new EnumOptionData(accountUsage.getValue().longValue(),
        accountUsage.getCode(),
        accountUsage.toString());
    return optionData;
  }

  public static List<EnumOptionData> gLAccountUsage(final GLAccountUsage[] accountUsages) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final GLAccountUsage accountUsage : accountUsages) {
      optionData.add(gLAccountUsage(accountUsage));
    }
    return optionData;
  }

  public static EnumOptionData journalEntryType(final int id) {
    return journalEntryType(JournalEntryType.fromInt(id));
  }

  public static EnumOptionData journalEntryType(final JournalEntryType journalEntryType) {
    return new EnumOptionData(journalEntryType.getValue().longValue(), journalEntryType.getCode(),
        journalEntryType.toString());
  }

  public static List<EnumOptionData> journalEntryTypes(final JournalEntryType[] journalEntryTypes) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final JournalEntryType journalEntryType : journalEntryTypes) {
      optionData.add(journalEntryType(journalEntryType));
    }
    return optionData;
  }

  public static EnumOptionData portfolioProductType(final int id) {
    return portfolioProductType(PortfolioProductType.fromInt(id));
  }

  public static EnumOptionData portfolioProductType(
      final PortfolioProductType portfolioProductType) {
    final EnumOptionData optionData = new EnumOptionData(
        portfolioProductType.getValue().longValue(), portfolioProductType.getCode(),
        portfolioProductType.toString());
    return optionData;
  }

  public static EnumOptionData accountingRuleType(final int id) {
    return accountingRuleType(AccountingRuleType.fromInt(id));
  }

  public static EnumOptionData accountingRuleType(final AccountingRuleType type) {
    final EnumOptionData optionData = new EnumOptionData(type.getValue().longValue(),
        type.getCode(), type.toString());
    return optionData;
  }

  public static List<EnumOptionData> accountingRuleTypes(
      final AccountingRuleType[] accountingRuleTypes) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final AccountingRuleType accountingRuleType : accountingRuleTypes) {
      optionData.add(accountingRuleType(accountingRuleType));
    }
    return optionData;
  }

}
