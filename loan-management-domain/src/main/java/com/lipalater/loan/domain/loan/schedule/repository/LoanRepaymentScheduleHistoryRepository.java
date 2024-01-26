package com.lipalater.loan.domain.loan.schedule.repository;

import com.lipalater.loan.domain.loan.schedule.entity.LoanRepaymentScheduleHistory;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface LoanRepaymentScheduleHistoryRepository extends
    BaseRepository<LoanRepaymentScheduleHistory, Long> {

  List<LoanRepaymentScheduleHistory> saveAll(
      List<LoanRepaymentScheduleHistory> loanRepaymentScheduleHistoryList);

}
