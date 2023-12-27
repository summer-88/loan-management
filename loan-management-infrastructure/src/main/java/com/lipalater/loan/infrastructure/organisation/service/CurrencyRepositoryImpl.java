package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.infrastructure.organisation.mapper.CurrencyMapper;
import com.lipalater.loan.infrastructure.organisation.repository.AllCurrencyRepository;
import com.lipalater.loan.infrastructure.organisation.repository.CurrencyJpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class CurrencyRepositoryImpl implements CurrencyRepository {

  private final CurrencyJpaRepository currencyJpaRepository;

  private final AllCurrencyRepository allCurrencyRepository;

  private final CurrencyMapper currencyMapper;

  @Override
  public Optional<Currency> findByCode(String code) {
    return currencyJpaRepository.findByCode(code)
        .map(currencyMapper::toDomain);
  }

  @Override
  public Optional<Currency> findAllByCode(String code) {
    return allCurrencyRepository.findByCode(code)
        .map(currencyMapper::toDomain);
  }

  @Override
  public List<Currency> findAll() {
    return currencyMapper.allToDomainList(allCurrencyRepository.findAll());
  }

  @Override
  public List<Currency> findSelected() {
    return currencyMapper.toDomainList(currencyJpaRepository.findAll());
  }

  @Override
  public void saveSelected(Set<Currency> currencies) {
    currencyJpaRepository.deleteAll();
    currencyJpaRepository.saveAll(currencyMapper.toEntitySet(currencies));
  }

  @Override
  public Currency save(Currency currency) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Optional<Currency> find(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
