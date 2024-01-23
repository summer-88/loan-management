package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanQry extends PageQuery {

  private String accountNumber;

  private LoanStatus loanStatus;
}
