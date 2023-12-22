package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.infrastructure.accounting.entity.AccountingRuleEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AccountingRuleJpaRepository extends JpaRepository<AccountingRuleEntity, Long>,
    JpaSpecificationExecutor<AccountingRuleEntity> {

  Optional<AccountingRuleEntity> findByNameIgnoreCase(String name);
}
