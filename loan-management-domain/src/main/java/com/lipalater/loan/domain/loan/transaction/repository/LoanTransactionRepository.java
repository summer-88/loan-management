package com.lipalater.loan.domain.loan.transaction.repository;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface LoanTransactionRepository extends BaseRepository<LoanTransaction, Long> {

  List<LoanTransaction> findByLoanId(Long loanId);

  LoanTransaction findByLoanIdAndTransactionId(Long loanId, Long transactionId);
}
