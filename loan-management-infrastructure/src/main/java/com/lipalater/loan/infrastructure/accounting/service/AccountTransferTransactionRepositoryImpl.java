package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import com.lipalater.loan.domain.accounting.repository.AccountTransferTransactionRepository;
import com.lipalater.loan.infrastructure.accounting.repository.AccountTransferTransactionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class AccountTransferTransactionRepositoryImpl implements
    AccountTransferTransactionRepository {

  private final AccountTransferTransactionJpaRepository accountTransferTransactionJpaRepository;

  @Override
  public boolean existsBySavingsTransactionId(Long transactionId) {
    return
        accountTransferTransactionJpaRepository.countByFromSavingsTransactionIdOrToSavingsTransactionId(
            transactionId, transactionId) > 0;
  }

  @Override
  public List<AccountTransferTransaction> findAllByLoanId(Long accountNumber) {
    return accountTransferTransactionJpaRepository.findAllByLoanId(accountNumber);
  }

  @Override
  public AccountTransferTransaction findByToLoanTransactionId(Long loanTransactionId) {
    return accountTransferTransactionJpaRepository.findByToLoanTransactionId(loanTransactionId);
  }

  @Override
  public AccountTransferTransaction save(AccountTransferTransaction accountTransferTransaction) {
    return accountTransferTransactionJpaRepository.save(accountTransferTransaction);
  }

  @Override
  public Optional<AccountTransferTransaction> find(Long id) {
    return accountTransferTransactionJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
