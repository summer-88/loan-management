package com.lipalater.loan.app.accounting.executor.query;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.model.OpeningBalance;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JournalOpeningBalanceQueryExecutor {

  private final JournalEntryRepository journalEntryRepository;

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  private final OfficeRepository officeRepository;

  private final GLAccountRepository glAccountRepository;

  public OpeningBalance find(Long officeId, String currencyCode) {
    Office office = officeRepository.find(officeId).orElse(null);
    Assert.isTrue(office != null, "office does not exist");

    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.findFirstByFinancialActivityType(
        FinancialActivityType.OPENING_BALANCES_TRANSFER_CONTRA);
    Assert.isTrue(financialActivityAccount != null,
        "Financial Activity account with for the financial Activity with opening balance transfer contra not found");
    Assert.isTrue(financialActivityAccount.getGlAccount().getType().equals(GLAccountType.EQUITY),
        "Global configuration 'office-opening-balances-contra-account' value is not an equity type account");

    Long contraId = financialActivityAccount.getGlAccount().getId();
    // 取出所有可用的，类型为Detail且id不等于contraId的GL账户，完后作为一个字段，写入JournalEntry中的GL账户字段，得到一个allOpeningTransactions列表（只有GL账户字段的值，其它值都是null)
    List<GLAccount> glAccounts = glAccountRepository.findByDisabledAndUsageAndIdNot(Boolean.FALSE,
        GLAccountUsage.DETAIL, contraId);
    List<JournalEntry> allOpeningTransactions = glAccounts.stream().map(g -> {
      JournalEntry journalEntry = new JournalEntry();
      journalEntry.setGlAccount(g);
      return journalEntry;
    }).toList();

    // 取出指定officeId和glAccountId的最后一条交易记录的transactionId作为contraTransactionId
    JournalEntry journalEntry = CharSequenceUtil.isBlank(currencyCode)
        ? journalEntryRepository.findFirstByOfficeAndGlAccountOrderByIdDesc(office,
        financialActivityAccount.getGlAccount())
        : journalEntryRepository.findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(office,
            financialActivityAccount.getGlAccount(), currencyCode);
    String contraTransactionId = journalEntry == null ? "" : journalEntry.getTransactionId();

    // 取出所有指定office，指定transactionId的记录列表
    List<JournalEntry> existingOpeningBalanceTransactions = new ArrayList<>();
    if (CharSequenceUtil.isNotBlank(contraTransactionId)) {
      existingOpeningBalanceTransactions = CharSequenceUtil.isBlank(currencyCode)
          ? journalEntryRepository.findByOfficeAndTransactionId(office, contraTransactionId)
          : journalEntryRepository.findByOfficeAndTransactionIdAndCurrencyCode(office,
              contraTransactionId, currencyCode);
    }

    // 遍历glAccount的id和contraId不同的记录，查看是否有相同transactionId的记录，如果有，证明是新加的交易记录，将这条journalEntry加入列表，否则认为是老的，将这条glAccount(上面封装成了journalEntry，见allOpeningTransactions）也加入列表
    List<JournalEntry> transactions = populateOpeningBalances(existingOpeningBalanceTransactions,
        allOpeningTransactions);
    final List<JournalEntry> assetAccountOpeningBalances = new ArrayList<>();
    final List<JournalEntry> liabilityAccountOpeningBalances = new ArrayList<>();
    final List<JournalEntry> incomeAccountOpeningBalances = new ArrayList<>();
    final List<JournalEntry> equityAccountOpeningBalances = new ArrayList<>();
    final List<JournalEntry> expenseAccountOpeningBalances = new ArrayList<>();

    transactions.forEach(t -> {
      if (t.getGlAccount().getType().equals(GLAccountType.ASSET)) {
        assetAccountOpeningBalances.add(t);
      } else if (t.getGlAccount().getType().equals(GLAccountType.LIABILITY)) {
        liabilityAccountOpeningBalances.add(t);
      } else if (t.getGlAccount().getType().equals(GLAccountType.EQUITY)) {
        equityAccountOpeningBalances.add(t);
      } else if (t.getGlAccount().getType().equals(GLAccountType.INCOME)) {
        incomeAccountOpeningBalances.add(t);
      } else if (t.getGlAccount().getType().equals(GLAccountType.EXPENSE)) {
        expenseAccountOpeningBalances.add(t);
      }
    });

    OpeningBalance openingBalance = new OpeningBalance();
    openingBalance.setOffice(office);
    openingBalance.setTransactionDate(LocalDate.now());
    openingBalance.setContraAccount(financialActivityAccount.getGlAccount());
    openingBalance.setAssetAccountOpeningBalances(assetAccountOpeningBalances);
    openingBalance.setLiabilityAccountOpeningBalances(liabilityAccountOpeningBalances);
    openingBalance.setEquityAccountOpeningBalances(equityAccountOpeningBalances);
    openingBalance.setIncomeAccountOpeningBalances(incomeAccountOpeningBalances);
    openingBalance.setExpenseAccountOpeningBalances(expenseAccountOpeningBalances);

    return openingBalance;
  }

  private List<JournalEntry> populateOpeningBalances(
      List<JournalEntry> existingOpeningBalanceTransactions,
      List<JournalEntry> allOpeningTransactions) {

    List<JournalEntry> allOpeningBalanceTransactions = new ArrayList<>(
        allOpeningTransactions.size());

    for (JournalEntry newOpeningBalanceTransaction : allOpeningTransactions) {
      boolean isNewTransactionAddedToCollection = false;

      for (JournalEntry existingOpeningBalanceTransaction : existingOpeningBalanceTransactions) {
        if (newOpeningBalanceTransaction.getGlAccount().getId()
            .equals(existingOpeningBalanceTransaction.getGlAccount().getId())) {
          allOpeningBalanceTransactions.add(existingOpeningBalanceTransaction);
          isNewTransactionAddedToCollection = true;
          break; // 这里有个问题是，如果这个id有多条transactionId相同的记录，这里只会加一条，比如一个CREDIT，一个DEBIT，这里加了一条后就break了，不确定是否问题
        }
      }

      if (!isNewTransactionAddedToCollection) {
        allOpeningBalanceTransactions.add(newOpeningBalanceTransaction);
      }
    }

    return allOpeningBalanceTransactions;
  }
}
