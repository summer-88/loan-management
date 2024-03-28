package com.lipalater.loan.domain.saving.account.repository;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * @author Tony 2024/3/6
 */
public interface SavingsAccountTransactionRepository extends
    BaseRepository<SavingsAccountTransaction, Long> {

  SavingsAccountTransaction findOneByIdAndSavingsAccountId(Long transactionId, Long savingsId);

  List<SavingsAccountTransaction> findTransactionsAfterPivotDate(SavingsAccount savingsAccount,
      LocalDate transactionDate);

  List<SavingsAccountTransaction> findTransactionRunningBalanceBeforePivotDate(
      SavingsAccount savingsAccount, LocalDate date);

  List<SavingsAccountTransaction> findBySavingsAccount(SavingsAccount savingsAccount);

}
