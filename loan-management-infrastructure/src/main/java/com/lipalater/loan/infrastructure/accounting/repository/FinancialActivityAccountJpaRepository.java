package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FinancialActivityAccountJpaRepository extends
    JpaRepository<FinancialActivityAccount, Long>,
    JpaSpecificationExecutor<FinancialActivityAccount> {

  FinancialActivityAccount findFirstByGlAccount_IdAndFinancialActivityType(Long glAccountId,
      FinancialActivityType financialActivityType);

  FinancialActivityAccount findFirstByFinancialActivityType(
      FinancialActivityType financialActivityType);
}
