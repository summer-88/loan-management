package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.transaction.repository.LoanTransactionRepository;
import com.lipalater.loan.infrastructure.loan.repository.LoanTransactionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class LoanTransactionRepositoryImpl implements LoanTransactionRepository {

  private final LoanTransactionJpaRepository loanTransactionJpaRepository;

  @Override
  public LoanTransaction save(LoanTransaction loanTransaction) {
    return loanTransactionJpaRepository.saveAndFlush(loanTransaction);
  }

  @Override
  public Optional<LoanTransaction> find(Long id) {
    return loanTransactionJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public List<LoanTransaction> findByLoanId(Long loanId) {
    return loanTransactionJpaRepository.findByLoanId(loanId);
  }

  @Override
  public LoanTransaction findByLoanIdAndTransactionId(Long loanId, Long transactionId) {
    return loanTransactionJpaRepository.findByLoanIdAndId(loanId, transactionId);
  }
}
