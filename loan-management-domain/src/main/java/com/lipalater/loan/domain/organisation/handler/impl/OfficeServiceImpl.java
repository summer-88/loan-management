package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.gateway.OfficeGateway;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.handler.OfficeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OfficeServiceImpl implements OfficeService {

    private final OfficeGateway officeGateway;

    @Override
    public Office getById(Integer id) {
        return officeGateway.getById(id);
    }
}
