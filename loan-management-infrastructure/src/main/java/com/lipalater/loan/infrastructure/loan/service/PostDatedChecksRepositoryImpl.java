package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.PostDatedChecks;
import com.lipalater.loan.domain.loan.account.repository.PostDatedChecksRepository;
import com.lipalater.loan.infrastructure.loan.repository.PostDatedChecksJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PostDatedChecksRepositoryImpl implements PostDatedChecksRepository {

  private final PostDatedChecksJpaRepository postDatedChecksJpaRepository;

  @Override
  public PostDatedChecks save(PostDatedChecks postDatedChecks) {
    return postDatedChecksJpaRepository.saveAndFlush(postDatedChecks);
  }

  @Override
  public Optional<PostDatedChecks> find(Long id) {
    return postDatedChecksJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    postDatedChecksJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public PostDatedChecks findByLoanRepaymentScheduleInstallmentAndStatus(
      LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment, Integer status) {
    return postDatedChecksJpaRepository.findByLoanRepaymentScheduleInstallmentAndStatus(
        loanRepaymentScheduleInstallment, status);
  }
}
