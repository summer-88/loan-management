package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.loan.account.LoanRepaymentScheduleDto;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanScheduleService {

  SingleResponse<LoanRepaymentScheduleDto> retrieveLoanReschedulePayment(Long id);
}
