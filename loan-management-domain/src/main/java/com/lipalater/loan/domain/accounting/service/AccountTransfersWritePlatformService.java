package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;

public interface AccountTransfersWritePlatformService {

    void updateLoanTransaction(Long loanTransactionId, LoanTransaction newLoanTransaction);
}
