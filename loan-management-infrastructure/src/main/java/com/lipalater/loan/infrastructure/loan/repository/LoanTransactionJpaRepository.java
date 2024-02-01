package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LoanTransactionJpaRepository extends JpaRepository<LoanTransaction, Long>,
    JpaSpecificationExecutor<LoanTransaction> {

  List<LoanTransaction> findByLoanId(Long loanId);

  LoanTransaction findByLoanIdAndId(Long loanId, Long transactionId);
}
