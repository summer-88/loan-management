package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.infrastracture.organisation.mapper.CurrencyMapper;
import com.lipalater.loan.infrastracture.organisation.repository.CurrencyJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class CurrencyRepositoryImpl implements CurrencyRepository {

    private final CurrencyJpaRepository currencyJpaRepository;

    private final CurrencyMapper currencyMapper;

    @Override
    public List<Currency> findAll() {
        return currencyMapper.toDomainList(currencyJpaRepository.findAll());
    }

    @Override
    public Currency save(Currency currency) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Optional<Currency> find(Integer id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Integer delete(Integer id) {
        throw new UnsupportedOperationException();
    }
}
