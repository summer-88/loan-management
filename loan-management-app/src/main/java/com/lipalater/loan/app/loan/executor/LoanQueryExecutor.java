package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.LoanQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanQueryExecutor {

  private final LoanRepository loanRepository;

  public PageResponse<Loan> findAll(LoanQry loanQry) {
    return loanRepository.findPage(loanQry);
  }

  public Loan find(Long id) {
    return loanRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, id));
  }
}
