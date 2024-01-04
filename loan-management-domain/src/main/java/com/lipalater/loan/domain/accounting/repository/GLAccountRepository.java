package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface GLAccountRepository extends BaseRepository<GLAccount, Long> {

  List<GLAccount> findByGlCodeOrNameIgnoreCase(String glCode, String name);

  List<GLAccount> findAll(GLAccountListQry glAccountListQry);

  PageResponse<GLAccount> getPage(GLAccountListQry glAccountListQry);

  List<GLAccount> findByTagIdIn(List<Long> tagIdList);

  List<GLAccount> findByDisabledAndUsageAndIdNot(Boolean disabled, GLAccountUsage usage, Long id);
}
