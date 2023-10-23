package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.CurrencyService;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CurrencyServiceImpl implements CurrencyService {

    private final CurrencyRepository currencyRepository;

    @Override
    public List<Currency> findAll() {
        return currencyRepository.findAll();
    }
}
