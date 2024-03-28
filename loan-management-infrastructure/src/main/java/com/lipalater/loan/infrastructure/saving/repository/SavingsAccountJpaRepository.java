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
 * @author Tony 2024/2/19
 */
public interface SavingsAccountJpaRepository extends JpaRepository<SavingsAccount, Long> {

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select st from SavingsAccountTransaction st where st.savingsAccount = :savingsAccount and st.dateOf >= :transactionDate order by st.dateOf,st.createdDate,st.id")
  List<SavingsAccountTransaction> findTransactionsAfterPivotDate(
      @Param("savingsAccount") SavingsAccount savingsAccount,
      @Param("transactionDate") LocalDate transactionDate);
}
