package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.rule.AccountingRuleDTO;
import com.lipalater.loan.dto.accounting.rule.PostAccountingRuleRequest;
import com.lipalater.loan.dto.accounting.rule.PutAccountingRuleRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface AccountingRuleService {

  SingleResponse<Result> createAccountingRule(PostAccountingRuleRequest postAccountingRuleRequest);

  SingleResponse<Result> updateAccountingRule(Long id,
      PutAccountingRuleRequest putAccountingRuleRequest);

  SingleResponse<AccountingRuleDTO> retrieveAccountingRule(Long id);

  PageResponse<AccountingRuleDTO> retrieveAllAccountingRules(PageQuery pageQuery);

  SingleResponse<Result> delete(Long id);
}
