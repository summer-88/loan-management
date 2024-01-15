package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GLAccountJpaRepository extends
    JpaRepository<GLAccount, Long>, JpaSpecificationExecutor<GLAccount> {

  List<GLAccount> findByGlCodeOrNameIgnoreCase(String glCode, String name);

  List<GLAccount> findByTagIdIn(List<Long> idList);

  List<GLAccount> findByDisabledAndUsageAndIdNot(Boolean disabled, GLAccountUsage usage,
      Long id);
}