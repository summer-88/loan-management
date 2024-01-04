package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.dto.loan.enums.LoanStatus;

public interface LoanLifecycleStateMachine {

  LoanStatus transition(LoanEvent loanEvent, LoanStatus from);
}
