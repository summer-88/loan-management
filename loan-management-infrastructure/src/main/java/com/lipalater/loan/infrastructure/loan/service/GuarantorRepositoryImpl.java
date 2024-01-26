package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.guarantor.entity.Guarantor;
import com.lipalater.loan.domain.loan.guarantor.repository.GuarantorRepository;
import com.lipalater.loan.infrastructure.loan.repository.GuarantorJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class GuarantorRepositoryImpl implements GuarantorRepository {

  private final GuarantorJpaRepository guarantorJpaRepository;

  @Override
  public Guarantor findByLoanAndId(Loan loan, Long id) {
    return null;
  }

  @Override
  public List<Guarantor> findByLoan(Loan loan) {
    return null;
  }

  @Override
  public List<Guarantor> findByLoanId(Long loanId) {
    return guarantorJpaRepository.findByLoan_Id(loanId);
  }

  @Override
  public Guarantor save(Guarantor guarantor) {
    return null;
  }

  @Override
  public Optional<Guarantor> find(Long id) {
    return Optional.empty();
  }

  @Override
  public Long delete(Long id) {
    return null;
  }
}
