package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.dto.loan.account.LoanDTO;
import org.springframework.stereotype.Service;

@Service("accrualBasedAccountingProcessorForLoan")
public class AccrualBasedAccountingProcessorForLoan implements AccountingProcessorForLoan {

  @Override
  public void createJournalEntriesForLoan(LoanDTO loanDTO) {

  }
}
