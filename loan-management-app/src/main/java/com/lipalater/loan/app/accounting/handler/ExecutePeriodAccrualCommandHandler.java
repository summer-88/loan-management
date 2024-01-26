package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.accounting.command.ExecutePeriodAccrualCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.repository.AccrualRepository;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.domain.loan.account.service.LoanAccrualService;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ACCRUAL, action = ActionName.EXECUTE)
@Slf4j
public class ExecutePeriodAccrualCommandHandler implements
    CommandSourceHandler<ExecutePeriodAccrualCommand, Result> {

  private final AccrualRepository accrualRepository;

  private final LoanAccrualService loanAccrualService;

  @Override
  public SingleResponse<Result> processCommand(ExecutePeriodAccrualCommand command) {
    LocalDate tillDate = LocalDateTimeUtil.parseDate(command.getPostPeriodicAccrualRequest()
        .getTillDate());
    List<LoanScheduleAccrualData> loanScheduleAccrualDataList = accrualRepository.retrievePeriodicAccrualData(
        tillDate);

    loanAccrualService.addPeriodicAccruals(tillDate, loanScheduleAccrualDataList);

    return SingleResponse.of(null);
  }
}
