package com.lipalater.loan.app.accounting.executor.query;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GLAccountQueryExecutor {

  private final GLAccountRepository glAccountRepository;

  public List<GLAccount> list(GLAccountListQry glAccountListQry) {
    return glAccountRepository.findAll(glAccountListQry);
  }

  public PageResponse<GLAccount> page(GLAccountListQry glAccountListQry) {
    return glAccountRepository.getPage(glAccountListQry);
  }

  public GLAccount find(Long id) {
    return glAccountRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_ACCOUNT, id));
  }
}
