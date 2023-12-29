package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.infrastructure.accounting.entity.FinancialActivityAccountEntity;
import com.lipalater.loan.infrastructure.accounting.mapper.FinancialActivityAccountMapper;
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

  private final FinancialActivityAccountMapper financialActivityAccountMapper;

  @Override
  @Transactional
  public FinancialActivityAccount findFirstByGlAccountIdAndFinancialActivityType(Long glAccountId,
      FinancialActivityType financialActivityType) {
    return financialActivityAccountMapper.toDomain(financialActivityAccountJpaRepository
        .findFirstByGlAccountIdAndFinancialActivityType(glAccountId, financialActivityType));
  }

  @Override
  @Transactional
  public List<FinancialActivityAccount> findAll() {
    return financialActivityAccountMapper.toDomainList(
        financialActivityAccountJpaRepository.findAll());
  }

  @Override
  @Transactional
  public FinancialActivityAccount findFirstByFinancialActivityType(
      FinancialActivityType financialActivityType) {
    return financialActivityAccountMapper.toDomain(
        financialActivityAccountJpaRepository.findFirstByFinancialActivityType(
            financialActivityType));
  }

  @Override
  @Transactional
  public FinancialActivityAccount save(FinancialActivityAccount financialActivityAccount) {
    FinancialActivityAccountEntity entity = financialActivityAccountMapper.toEntity(
        financialActivityAccount);
    entity = financialActivityAccountJpaRepository.save(entity);
    return financialActivityAccountMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<FinancialActivityAccount> find(Long id) {
    return financialActivityAccountJpaRepository.findById(id)
        .map(financialActivityAccountMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    financialActivityAccountJpaRepository.deleteById(id);

    return id;
  }
}
