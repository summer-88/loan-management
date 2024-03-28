package com.lipalater.loan.infrastructure.saving;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import com.lipalater.loan.domain.saving.account.repository.SavingsAccountTransactionRepository;
import com.lipalater.loan.infrastructure.saving.repository.SavingsAccountTransactionJpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * @author Tony 2024/3/6
 */
@RequiredArgsConstructor
@Repository
public class SavingsAccountTransactionRepositoryImpl implements
    SavingsAccountTransactionRepository {

  private final SavingsAccountTransactionJpaRepository savingsAccountTransactionJpaRepository;

  @Override
  public SavingsAccountTransaction findOneByIdAndSavingsAccountId(Long transactionId,
      Long savingsId) {
    return savingsAccountTransactionJpaRepository.findOneByIdAndSavingsAccountId(transactionId,
        savingsId);
  }

  @Override
  public List<SavingsAccountTransaction> findTransactionsAfterPivotDate(
      SavingsAccount savingsAccount, LocalDate transactionDate) {
    return savingsAccountTransactionJpaRepository.findTransactionsAfterPivotDate(savingsAccount,
        transactionDate);
  }

  @Override
  public List<SavingsAccountTransaction> findTransactionRunningBalanceBeforePivotDate(
      SavingsAccount savingsAccount, LocalDate date) {
    return savingsAccountTransactionJpaRepository.findTransactionRunningBalanceBeforePivotDate(
        savingsAccount, date);
  }

  @Override
  public List<SavingsAccountTransaction> findBySavingsAccount(SavingsAccount savingsAccount) {
    return savingsAccountTransactionJpaRepository.findBySavingsAccount(savingsAccount);
  }

  @Override
  public SavingsAccountTransaction save(SavingsAccountTransaction savingsAccountTransaction) {
    return savingsAccountTransactionJpaRepository.saveAndFlush(savingsAccountTransaction);
  }

  @Override
  public Optional<SavingsAccountTransaction> find(Long id) {
    return savingsAccountTransactionJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    savingsAccountTransactionJpaRepository.deleteById(id);
    return id;
  }
}
