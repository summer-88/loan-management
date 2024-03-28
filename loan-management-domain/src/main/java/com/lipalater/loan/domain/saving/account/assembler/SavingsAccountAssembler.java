package com.lipalater.loan.domain.saving.account.assembler;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import com.lipalater.loan.domain.saving.account.helper.SavingsHelper;
import com.lipalater.loan.domain.saving.account.repository.SavingsAccountRepository;
import com.lipalater.loan.domain.saving.account.repository.SavingsAccountTransactionRepository;
import com.lipalater.loan.domain.saving.account.wrapper.SavingsAccountTransactionSummaryWrapper;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author Tony 2024/2/19
 */
@Service
@RequiredArgsConstructor
public class SavingsAccountAssembler {

  private final SavingsAccountRepository savingsAccountRepository;
  private final SavingsAccountTransactionRepository savingsAccountTransactionRepository;
  private final ConfigurationDomainService configurationDomainService;
  private final SavingsAccountTransactionSummaryWrapper savingsAccountTransactionSummaryWrapper;
  private final SavingsHelper savingsHelper;


  public SavingsAccount assembleFrom(final Long savingsId, final boolean backdatedTxnsAllowedTill) {
    SavingsAccount account = this.savingsAccountRepository.findSavingsWithNotFoundDetection(savingsId, backdatedTxnsAllowedTill);
    return loadTransactionsToSavingsAccount(account, backdatedTxnsAllowedTill);
  }

  public SavingsAccount loadTransactionsToSavingsAccount(final SavingsAccount account, final boolean backdatedTxnsAllowedTill) {
    List<SavingsAccountTransaction> savingsAccountTransactions;
    if (backdatedTxnsAllowedTill) {
      LocalDate pivotDate = account.getSummary().getInterestPostedTillDate();
      boolean isNotPresent = pivotDate == null;
      if (!isNotPresent) {
        // Get savings account transactions
        if (isRelaxingDaysConfigForPivotDateEnabled()) {
          final Long relaxingDaysForPivotDate = this.configurationDomainService.retrieveRelaxingDaysConfigForPivotDate();
          LocalDate interestPostedTillDate = account.getSummary().getInterestPostedTillDate();
          savingsAccountTransactions = this.savingsAccountTransactionRepository.findTransactionsAfterPivotDate(account,
              interestPostedTillDate.minusDays(relaxingDaysForPivotDate));

          savingsAccountTransactions.getFirst().getSavingsAccount()
              .setStartInterestCalculationDate(interestPostedTillDate.minusDays(relaxingDaysForPivotDate));
          List<SavingsAccountTransaction> pivotDateTransaction = this.savingsAccountTransactionRepository
              .findTransactionRunningBalanceBeforePivotDate(account,
                  interestPostedTillDate.minusDays(relaxingDaysForPivotDate + 1));
          if (pivotDateTransaction != null && !pivotDateTransaction.isEmpty()) {
            account.getSummary().setRunningBalanceOnPivotDate(pivotDateTransaction.getLast()
                .getRunningBalance(account.getCurrency()).getAmount());
          }
        } else {
          savingsAccountTransactions = this.savingsAccountTransactionRepository.findTransactionsAfterPivotDate(account,
              account.getSummary().getInterestPostedTillDate());
        }

        if (savingsAccountTransactions != null && !savingsAccountTransactions.isEmpty()) {
          // Update transient variable
          account.setSavingsAccountTransactions(savingsAccountTransactions);
        }
      } else {
        savingsAccountTransactions = this.savingsAccountTransactionRepository.findBySavingsAccount(account);
        account.setSavingsAccountTransactions(savingsAccountTransactions);
      }
    }

    account.setHelpers(this.savingsAccountTransactionSummaryWrapper, this.savingsHelper);
    return account;
  }


  public boolean isRelaxingDaysConfigForPivotDateEnabled() {
    return this.configurationDomainService.isRelaxingDaysConfigForPivotDateEnabled();
  }
}
