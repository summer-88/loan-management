package com.lipalater.loan.app.accounting.executor.query;

import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountingRuleQueryExecutor {

  private final AccountingRuleRepository accountingRuleRepository;

  public AccountingRule find(Long id) {
    return accountingRuleRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.ACCOUNTING_RULE, id));
  }

  public List<AccountingRule> list() {
    return accountingRuleRepository.findAll();
  }

  public PageResponse<AccountingRule> page(PageQuery pageQuery) {
    return accountingRuleRepository.getPage(pageQuery);
  }
}
