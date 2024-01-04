package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GLAccountJpaRepository extends
    JpaRepository<GLAccountEntity, Long>, JpaSpecificationExecutor<GLAccountEntity> {

  List<GLAccountEntity> findByGlCodeOrNameIgnoreCase(String glCode, String name);

  List<GLAccountEntity> findByTagIdIn(List<Long> idList);

  List<GLAccountEntity> findByDisabledAndUsageAndIdNot(Boolean disabled, GLAccountUsage usage,
      Long id);
}