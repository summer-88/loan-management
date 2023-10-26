package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.handler.ProductChargeService;
import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.domain.loan.repository.ProductChargeRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductChargeServiceImpl implements ProductChargeService {

    private final ProductChargeRepository chargeRepository;

    @Override
    public PageResponse<ProductCharge> findByName(String name, PageQuery pageQuery) {
        return chargeRepository.findByName(name, pageQuery);
    }

    @Override
    public Integer save(ProductCharge productCharge) {
        return chargeRepository.save(productCharge).getId();
    }

    @Override
    public ProductCharge findById(Integer id) {
        return chargeRepository.find(id).orElseThrow(() -> ExceptionFactory.notFound("loan product charge", id));
    }

    @Override
    public Integer delete(Integer id) {
        return chargeRepository.delete(id);
    }
}
