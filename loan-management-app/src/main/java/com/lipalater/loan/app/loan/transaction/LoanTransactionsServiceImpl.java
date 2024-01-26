package com.lipalater.loan.app.loan.transaction;

import com.lipalater.loan.api.loan.LoanTransactionsService;
import com.lipalater.loan.app.loan.executor.LoanQueryExecutor;
import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.infrastructure.loan.mapper.LoanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class LoanTransactionsServiceImpl implements LoanTransactionsService {

  private final LoanQueryExecutor loanQueryExecutor;

  private final LoanMapper loanMapper;

  @Override
  @Transactional
  public MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(Long id) {
    return MultiResponse.of(loanMapper.getTransactions(loanQueryExecutor.find(id)));
  }
}
