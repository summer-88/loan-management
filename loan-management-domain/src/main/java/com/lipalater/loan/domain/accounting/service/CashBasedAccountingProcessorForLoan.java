package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.dto.loan.account.LoanDTO;
import org.springframework.stereotype.Service;

@Service("cashBasedAccountingProcessorForLoan")
public class CashBasedAccountingProcessorForLoan implements AccountingProcessorForLoan {

  @Override
  public void createJournalEntriesForLoan(LoanDTO loanDTO) {

  }
}
