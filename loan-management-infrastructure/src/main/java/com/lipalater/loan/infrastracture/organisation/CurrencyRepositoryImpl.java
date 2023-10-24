package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.SysException;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.infrastracture.organisation.mapper.CurrencyMapper;
import com.lipalater.loan.infrastracture.organisation.repository.CurrencyJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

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
        throw new SysException("not supported");
    }

    @Override
    public Currency find(Integer id) {
        throw new SysException("not supported");
    }

    @Override
    public Integer delete(Integer id) {
        throw new SysException("not supported");
    }
}
