package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountTransferTransactionJpaRepository extends
    JpaRepository<AccountTransferTransaction, Long>,
    JpaSpecificationExecutor<AccountTransferTransaction> {

  @Query(value = "SELECT COUNT(*) > 0 FROM m_account_transfer_transaction WHERE from_savings_transaction_id = :transactionId OR to_savings_transaction_id = :transactionId", nativeQuery = true)
  boolean existsByTransactionId(@Param("transactionId") Long transactionId);

  @Query("select att from AccountTransferTransaction att where att.toLoanTransaction.id= :loanTransactionId and att.reversed=false")
  AccountTransferTransaction findByToLoanTransactionId(
      @Param("loanTransactionId") Long loanTransactionId);
}
