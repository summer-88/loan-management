package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.ChargeService;
import com.lipalater.loan.domain.organisation.model.Charge;
import com.lipalater.loan.domain.organisation.repository.ChargeRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ChargeServiceImpl implements ChargeService {

    private final ChargeRepository chargeRepository;

    @Override
    public PageResponse<Charge> findByName(String name, PageQuery pageQuery) {
        return chargeRepository.findByName(name, pageQuery);
    }

    @Override
    public SingleResponse<Integer> save(Charge charge) {
        return SingleResponse.of(chargeRepository.save(charge).getId());
    }

    @Override
    public SingleResponse<Charge> findById(Integer id) {
        return SingleResponse.of(chargeRepository.find(id));
    }

    @Override
    public SingleResponse<Integer> delete(Integer id) {
        return SingleResponse.of(chargeRepository.delete(id));
    }
}
