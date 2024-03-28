package com.lipalater.loan.infrastructure.saving.repository;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import jakarta.persistence.LockModeType;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * @author Tony 2024/3/6
 */
public interface SavingsAccountTransactionJpaRepository extends
    JpaRepository<SavingsAccountTransaction, Long> {

  @Query("select sat from SavingsAccountTransaction sat where sat.id = :transactionId and sat.savingsAccount.id = :savingsId")
  SavingsAccountTransaction findOneByIdAndSavingsAccountId(
      @Param("transactionId") Long transactionId, @Param("savingsId") Long savingsId);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select st from SavingsAccountTransaction st where st.savingsAccount = :savingsAccount and st.dateOf >= :transactionDate order by st.dateOf,st.createdDate,st.id")
  List<SavingsAccountTransaction> findTransactionsAfterPivotDate(@Param("savingsAccount") SavingsAccount savingsAccount,
      @Param("transactionDate") LocalDate transactionDate);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select st from SavingsAccountTransaction st where st.savingsAccount = :savingsAccount and st.dateOf = :date and st.reversalTransaction is false and st.reversed is false order by st.id")
  List<SavingsAccountTransaction> findTransactionRunningBalanceBeforePivotDate(@Param("savingsAccount") SavingsAccount savingsAccount,
      @Param("date") LocalDate date);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  List<SavingsAccountTransaction> findBySavingsAccount(@Param("savingsAccount") SavingsAccount savingsAccount);

}
