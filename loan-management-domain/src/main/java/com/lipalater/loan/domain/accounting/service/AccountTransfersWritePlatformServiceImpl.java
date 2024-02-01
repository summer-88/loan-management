package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import com.lipalater.loan.domain.accounting.repository.AccountTransferTransactionRepository;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.dto.accounting.enums.PortfolioAccountType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class AccountTransfersWritePlatformServiceImpl implements
    AccountTransfersWritePlatformService {

  private final AccountTransferTransactionRepository accountTransferTransactionRepository;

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

  }


}
