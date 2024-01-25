package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface AccountTransferTransactionRepository extends
    BaseRepository<AccountTransferTransaction, Long> {

  boolean existsBySavingsTransactionId(Long transactionId);

  AccountTransferTransaction findByToLoanTransactionId(Long loanTransactionId);
}
