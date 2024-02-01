package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.dto.accounting.enums.PortfolioAccountType;

public interface AccountTransfersWritePlatformService {

  void updateLoanTransaction(Long loanTransactionId, LoanTransaction newLoanTransaction);

  void reverseAllTransactions(Long accountId, PortfolioAccountType accountTypeId);
}
