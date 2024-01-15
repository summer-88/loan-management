package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.AccountingRule;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AccountingRuleJpaRepository extends JpaRepository<AccountingRule, Long>,
    JpaSpecificationExecutor<AccountingRule> {

  Optional<AccountingRule> findByNameIgnoreCase(String name);
}
