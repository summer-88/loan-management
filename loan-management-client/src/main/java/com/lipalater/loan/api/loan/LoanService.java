package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.loan.info.LoanDTO;
import com.lipalater.loan.dto.loan.product.LoanListByStatusQry;
import com.lipalater.loan.dto.shared.MultiResponse;

public interface LoanService {

  MultiResponse<LoanDTO> listByStatus(LoanListByStatusQry loanListByStatusQry);
}
