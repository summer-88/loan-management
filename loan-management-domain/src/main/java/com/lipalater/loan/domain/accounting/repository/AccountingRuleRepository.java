package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface AccountingRuleRepository extends BaseRepository<AccountingRule, Long> {

  AccountingRule findByNameIgnoreCase(String name);

  List<AccountingRule> findAll();

  PageResponse<AccountingRule> getPage(PageQuery pageQuery);
}
