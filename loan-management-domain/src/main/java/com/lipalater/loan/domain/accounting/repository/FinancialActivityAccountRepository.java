package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import java.util.List;

public interface FinancialActivityAccountRepository extends
    BaseRepository<FinancialActivityAccount, Long> {

  FinancialActivityAccount findFirstByGlAccountIdAndFinancialActivityType(Long glAccountId,
      FinancialActivityType financialActivityType);

  List<FinancialActivityAccount> findAll();

  FinancialActivityAccount findFirstByFinancialActivityType(
      FinancialActivityType financialActivityType);
}
