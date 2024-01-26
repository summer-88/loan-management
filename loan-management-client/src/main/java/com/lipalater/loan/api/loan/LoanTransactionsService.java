package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.shared.MultiResponse;

public interface LoanTransactionsService {

  MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(Long id);
}
