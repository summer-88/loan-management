package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.infrastructure.accounting.repository.FinancialActivityAccountJpaRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class FinancialActivityAccountRepositoryImpl implements FinancialActivityAccountRepository {

  private final FinancialActivityAccountJpaRepository financialActivityAccountJpaRepository;

  @Override
  @Transactional
  public FinancialActivityAccount findFirstByGlAccountIdAndFinancialActivityType(Long glAccountId,
      FinancialActivityType financialActivityType) {
    return financialActivityAccountJpaRepository
        .findFirstByGlAccountIdAndFinancialActivityType(glAccountId, financialActivityType);
  }

  @Override
  @Transactional
  public List<FinancialActivityAccount> findAll() {
    return financialActivityAccountJpaRepository.findAll();
  }

  @Override
  @Transactional
  public FinancialActivityAccount findFirstByFinancialActivityType(
      FinancialActivityType financialActivityType) {
    return financialActivityAccountJpaRepository.findFirstByFinancialActivityType(
            financialActivityType);
  }

  @Override
  @Transactional
  public FinancialActivityAccount save(FinancialActivityAccount financialActivityAccount) {
    return financialActivityAccountJpaRepository.save(financialActivityAccount);
  }

  @Override
  @Transactional
  public Optional<FinancialActivityAccount> find(Long id) {
    return financialActivityAccountJpaRepository.findById(id);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    financialActivityAccountJpaRepository.deleteById(id);

    return id;
  }
}
