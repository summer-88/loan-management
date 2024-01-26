package com.lipalater.loan.domain.loan.account.service;

import com.lipalater.loan.domain.loan.account.model.Loan;

public interface LoanAccountDomainService {

  void recalculateAccruals(Loan loan);

  void recalculateAccruals(Loan loan, boolean isInterestCalculationHappened);
}
