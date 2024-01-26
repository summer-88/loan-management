package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.schedule.entity.LoanRepaymentScheduleHistory;
import com.lipalater.loan.domain.loan.schedule.repository.LoanRepaymentScheduleHistoryRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class LoanRepaymentScheduleHistoryRepositoryImpl implements
    LoanRepaymentScheduleHistoryRepository {

  @Override
  public List<LoanRepaymentScheduleHistory> saveAll(
      List<LoanRepaymentScheduleHistory> loanRepaymentScheduleHistoryList) {
    return null;
  }

  @Override
  public LoanRepaymentScheduleHistory save(
      LoanRepaymentScheduleHistory loanRepaymentScheduleHistory) {
    return null;
  }

  @Override
  public Optional<LoanRepaymentScheduleHistory> find(Long id) {
    return Optional.empty();
  }

  @Override
  public Long delete(Long id) {
    return null;
  }
}
