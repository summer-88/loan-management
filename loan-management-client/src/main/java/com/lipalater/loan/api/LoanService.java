package com.lipalater.loan.api;

import com.lipalater.loan.dto.LoanListByStatusQry;
import com.lipalater.loan.dto.loan.LoanDTO;
import com.lipalater.loan.dto.shared.MultiResponse;

public interface LoanService {

    MultiResponse<LoanDTO> listByStatus(LoanListByStatusQry loanListByStatusQry);
}
