package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.handler.OfficeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OfficeServiceImpl implements OfficeService {

    private final OfficeRepository officeRepository;

    @Override
    public Office getById(Integer id) {
        return officeRepository.find(id).orElseThrow(()->ExceptionFactory.notFound("office", id));
    }
}
