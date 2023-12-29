package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.infrastructure.accounting.entity.FinancialActivityAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FinancialActivityAccountJpaRepository extends
    JpaRepository<FinancialActivityAccountEntity, Long>,
    JpaSpecificationExecutor<FinancialActivityAccountEntity> {

  FinancialActivityAccountEntity findFirstByGlAccountIdAndFinancialActivityType(Long glAccountId,
      FinancialActivityType financialActivityType);

  FinancialActivityAccountEntity findFirstByFinancialActivityType(
      FinancialActivityType financialActivityType);
}
