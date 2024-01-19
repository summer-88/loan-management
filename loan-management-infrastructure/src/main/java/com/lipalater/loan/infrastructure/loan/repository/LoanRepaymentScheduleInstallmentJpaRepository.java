package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LoanRepaymentScheduleInstallmentJpaRepository extends
    JpaRepository<LoanRepaymentScheduleInstallment, Long> {

  @Query(value = "select * from m_loan_repayment_schedule ls", nativeQuery = true)
  List<LoanScheduleAccrualData> retrievePeriodicAccrualData();
}
