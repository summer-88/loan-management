package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface AccountTransferTransactionRepository extends
    BaseRepository<AccountTransferTransaction, Long> {

  boolean existsBySavingsTransactionId(Long transactionId);

  List<AccountTransferTransaction> findAllByLoanId(Long accountNumber);

  AccountTransferTransaction findByToLoanTransactionId(Long loanTransactionId);
}
