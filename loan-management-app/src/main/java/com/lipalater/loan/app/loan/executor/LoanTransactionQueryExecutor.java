package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.transaction.repository.LoanTransactionRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanTransactionQueryExecutor {

  private final LoanTransactionRepository loanTransactionRepository;

  public List<LoanTransaction> findByLoanId(Long loanId) {
    return loanTransactionRepository.findByLoanId(loanId);
  }

  public LoanTransaction findByLoanIdAndTransactionId(Long loanId, Long transactionId) {
    return loanTransactionRepository.findByLoanIdAndTransactionId(loanId, transactionId);
  }
}