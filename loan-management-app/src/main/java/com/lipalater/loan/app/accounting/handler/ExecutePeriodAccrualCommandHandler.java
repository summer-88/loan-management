package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.accounting.command.ExecutePeriodAccrualCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.repository.AccrualRepository;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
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

  private final AddPeriodicAccrualCommandHandler accrualCommandHandler;

  @Override
  public SingleResponse<Result> processCommand(ExecutePeriodAccrualCommand command) {
    LocalDate tillDate = LocalDateTimeUtil.parseDate(command.getPostPeriodicAccrualRequest()
        .getTillDate());
    List<LoanScheduleAccrualData> loanScheduleAccrualDatas = accrualRepository.retrievePeriodicAccrualData(
        tillDate);

    addPeriodicAccruals(tillDate, loanScheduleAccrualDatas);

    return SingleResponse.of(null);
  }

  public void addPeriodicAccruals(LocalDate tillDate,
      List<LoanScheduleAccrualData> loanScheduleAccrualDatas) {
    Map<Long, List<LoanScheduleAccrualData>> loanDataMap = loanScheduleAccrualDatas.stream()
        .collect(
            Collectors.groupingBy(LoanScheduleAccrualData::getLoanId));

    StringBuilder errors = new StringBuilder();
    for (Map.Entry<Long, List<LoanScheduleAccrualData>> mapEntry : loanDataMap.entrySet()) {
      try {
        accrualCommandHandler.addPeriodicAccruals(tillDate, mapEntry.getKey(), mapEntry.getValue());
      } catch (Exception e) {
        log.error("Failed to add accrual transaction for loan {}", mapEntry.getKey(), e);
        errors.append(" Failed to add accrual transaction for loan: ").append(mapEntry.getKey());
      }
    }

    if (!errors.isEmpty()) {
      throw new BizException(errors.toString());
    }
  }
}
