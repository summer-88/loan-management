package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.repository.RepaymentScheduleRepository;
import com.lipalater.loan.infrastructure.loan.repository.LoanRepaymentScheduleInstallmentJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class RepaymentScheduleRepositoryImpl implements RepaymentScheduleRepository {

  private final LoanRepaymentScheduleInstallmentJpaRepository loanRepaymentScheduleInstallmentJpaRepository;

  @Override
  public LoanRepaymentScheduleInstallment save(
      LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment) {
    return loanRepaymentScheduleInstallmentJpaRepository.save(loanRepaymentScheduleInstallment);
  }

  @Override
  public Optional<LoanRepaymentScheduleInstallment> find(Long id) {
    return loanRepaymentScheduleInstallmentJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
