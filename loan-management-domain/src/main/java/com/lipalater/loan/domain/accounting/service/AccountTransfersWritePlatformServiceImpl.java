package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import com.lipalater.loan.domain.accounting.repository.AccountTransferTransactionRepository;
import com.lipalater.loan.domain.loan.account.service.LoanAccountDomainService;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.saving.account.service.SavingsAccountWritePlatformService;
import com.lipalater.loan.dto.accounting.enums.PortfolioAccountType;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class AccountTransfersWritePlatformServiceImpl implements
    AccountTransfersWritePlatformService {

  private final AccountTransferTransactionRepository accountTransferTransactionRepository;

  private final LoanAccountDomainService loanAccountDomainService;

  private final SavingsAccountWritePlatformService savingsAccountWritePlatformService;

  @Override
  @Transactional
  public void updateLoanTransaction(final Long loanTransactionId,
      final LoanTransaction newLoanTransaction) {
    final AccountTransferTransaction transferTransaction = this.accountTransferTransactionRepository.findByToLoanTransactionId(
        loanTransactionId);
    if (transferTransaction != null) {
      transferTransaction.updateToLoanTransaction(newLoanTransaction);
      this.accountTransferTransactionRepository.save(transferTransaction);
    }
  }

  @Override
  public void reverseAllTransactions(Long accountId, PortfolioAccountType accountTypeId) {
    List<AccountTransferTransaction> accountTransfers = null;
    if (accountTypeId.isLoanAccount()) {
      accountTransfers = this.accountTransferTransactionRepository.findAllByLoanId(accountId);
    }
    if (accountTransfers != null && !accountTransfers.isEmpty()) {
      undoTransactions(accountTransfers);
    }
  }

  private void undoTransactions(final List<AccountTransferTransaction> accountTransfers) {
    for (final AccountTransferTransaction accountTransfer : accountTransfers) {
      if (accountTransfer.getFromLoanTransaction() != null) {
        this.loanAccountDomainService.reverseTransfer(accountTransfer.getFromLoanTransaction());
      }
      if (accountTransfer.getToLoanTransaction() != null) {
        this.loanAccountDomainService.reverseTransfer(accountTransfer.getToLoanTransaction());
      }
      if (accountTransfer.getFromTransaction() != null) {
        this.savingsAccountWritePlatformService.undoTransaction(
            accountTransfer.accountTransferDetails().fromSavingsAccount().getId(), accountTransfer.getFromTransaction().getId(),
            true);
      }
      if (accountTransfer.getToSavingsTransaction() != null) {
        this.savingsAccountWritePlatformService.undoTransaction(accountTransfer.accountTransferDetails().toSavingsAccount().getId(),
            accountTransfer.getToSavingsTransaction().getId(), true);
      }
      accountTransfer.reverse();
      this.accountTransferTransactionRepository.save(accountTransfer);
    }
  }


}
