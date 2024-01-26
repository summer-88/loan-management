package com.lipalater.loan.app.loan.schedule;

import com.lipalater.loan.api.loan.LoanScheduleService;
import com.lipalater.loan.app.loan.executor.LoanQueryExecutor;
import com.lipalater.loan.dto.loan.account.LoanRepaymentScheduleDto;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.LoanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class LoanScheduleServiceImpl implements LoanScheduleService {

  private final LoanQueryExecutor loanQueryExecutor;

  private final LoanMapper loanMapper;

  @Override
  @Transactional
  public SingleResponse<LoanRepaymentScheduleDto> retrieveLoanReschedulePayment(Long id) {
    return SingleResponse.of(loanMapper.getRepaymentSchedule(loanQueryExecutor.find(id)));
  }
}
