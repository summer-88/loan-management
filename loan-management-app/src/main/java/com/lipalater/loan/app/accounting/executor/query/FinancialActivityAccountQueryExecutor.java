package com.lipalater.loan.app.accounting.executor.query;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FinancialActivityAccountQueryExecutor {

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  public FinancialActivityAccount find(Long id) {
    return financialActivityAccountRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FINANCIAL_ACTIVITY_ACCOUNT, id));
  }

  public List<FinancialActivityAccount> list() {
    return financialActivityAccountRepository.findAll();
  }
}
