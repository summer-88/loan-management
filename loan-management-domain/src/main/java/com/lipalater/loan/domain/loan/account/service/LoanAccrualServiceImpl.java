package com.lipalater.loan.domain.loan.account.service;

import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class LoanAccrualServiceImpl implements LoanAccrualService {

  private final LoanAccrualWriteService loanAccrualWriteService;

  @Override
  public void addPeriodicAccruals(LocalDate tillDate,
      List<LoanScheduleAccrualData> loanScheduleAccrualData) {
    Map<Long, List<LoanScheduleAccrualData>> loanDataMap = loanScheduleAccrualData.stream()
        .collect(
            Collectors.groupingBy(LoanScheduleAccrualData::getLoanId));

    StringBuilder errors = new StringBuilder();
    for (Map.Entry<Long, List<LoanScheduleAccrualData>> mapEntry : loanDataMap.entrySet()) {
      try {
        loanAccrualWriteService.addPeriodicAccruals(tillDate, mapEntry.getKey(),
            mapEntry.getValue());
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
