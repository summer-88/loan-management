package com.lipalater.loan.domain.saving.account.service;

import com.lipalater.loan.domain.saving.account.assembler.SavingsAccountAssembler;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import com.lipalater.loan.domain.saving.account.exception.SavingsAccountTransactionNotFoundException;
import com.lipalater.loan.domain.saving.account.exception.TransactionBeforePivotDateNotAllowed;
import com.lipalater.loan.domain.saving.account.repository.SavingsAccountTransactionRepository;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author Tony 2024/2/19
 */
@Service
@RequiredArgsConstructor
public class SavingsAccountWritePlatformServiceImpl implements SavingsAccountWritePlatformService{

  private final ConfigurationDomainService configurationDomainService;

  private final SavingsAccountAssembler savingAccountAssembler;

  private final SavingsAccountTransactionRepository savingsAccountTransactionRepository;

  @Override
  public void undoTransaction(Long savingsId, Long transactionId,
      boolean allowAccountTransferModification) {

    final boolean isSavingsInterestPostingAtCurrentPeriodEnd = this.configurationDomainService
        .isSavingsInterestPostingAtCurrentPeriodEnd();
    final Integer financialYearBeginningMonth = this.configurationDomainService.retrieveFinancialYearBeginningMonth();
    final SavingsAccount account = this.savingAccountAssembler.assembleFrom(savingsId, false);
    final Set<Long> existingTransactionIds = new HashSet<>();
    final Set<Long> existingReversedTransactionIds = new HashSet<>();
    updateExistingTransactionsDetails(account, existingTransactionIds, existingReversedTransactionIds);

    final SavingsAccountTransaction savingsAccountTransaction = this.savingsAccountTransactionRepository
        .findOneByIdAndSavingsAccountId(transactionId, savingsId);
    if (savingsAccountTransaction == null) {
      throw new SavingsAccountTransactionNotFoundException(savingsId, transactionId);
    }

    this.validateTransactionWithPivotDate(savingsAccountTransaction.getTransactionLocalDate(), account);

  }

  private void updateExistingTransactionsDetails(SavingsAccount account, Set<Long> existingTransactionIds,
      Set<Long> existingReversedTransactionIds) {
    existingTransactionIds.addAll(account.findExistingTransactionIds());
    existingReversedTransactionIds.addAll(account.findExistingReversedTransactionIds());
  }

  public void validateTransactionWithPivotDate(final LocalDate transactionDate, final SavingsAccount savingsAccount) {

    final boolean backdatedTxnsAllowedTill = this.configurationDomainService.retrievePivotDateConfig();
    final boolean isRelaxingDaysConfigOn = this.configurationDomainService.isRelaxingDaysConfigForPivotDateEnabled();

    final LocalDate lastInterestPostingDate = savingsAccount.getSummary().getInterestPostedTillDate();

    if (backdatedTxnsAllowedTill && lastInterestPostingDate != null) {
      LocalDate pivotDate = lastInterestPostingDate;
      if (isRelaxingDaysConfigOn) {
        pivotDate = pivotDate.minusDays(this.configurationDomainService.retrieveRelaxingDaysConfigForPivotDate());
      }
      if (pivotDate.isAfter(transactionDate)) {
        throw new TransactionBeforePivotDateNotAllowed(transactionDate, pivotDate);
      }
    }
  }
}
