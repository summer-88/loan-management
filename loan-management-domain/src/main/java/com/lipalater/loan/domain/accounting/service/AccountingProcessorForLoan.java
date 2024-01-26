package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.dto.loan.account.LoanDTO;

public interface AccountingProcessorForLoan {

  void createJournalEntriesForLoan(LoanDTO loanDTO);
}
