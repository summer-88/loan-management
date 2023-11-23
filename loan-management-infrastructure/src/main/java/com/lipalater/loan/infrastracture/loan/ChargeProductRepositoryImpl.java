package com.lipalater.loan.infrastracture.loan;

import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.domain.loan.repository.ProductChargeRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.loan.entity.ChargeProductEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ChargeProductMapper;
import com.lipalater.loan.infrastracture.loan.repository.ChargeProductJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class ChargeProductRepositoryImpl implements ProductChargeRepository {

    private final ChargeProductJpaRepository chargeProductJpaRepository;

    private final ChargeProductMapper chargeProductMapper;

    private final PageUtils pageUtils;

    @Override
    public PageResponse<ProductCharge> findByName(String name, PageQuery pageQuery) {
        Page<ChargeProductEntity> page;

        if (StringUtils.hasText(name)) {
            page = chargeProductJpaRepository.findAll(pageUtils.getPageRequest(pageQuery));
        } else {
            page = chargeProductJpaRepository.findByName(name, pageUtils.getPageRequest(pageQuery));
        }

        return pageUtils.getPageResponse(page, chargeProductMapper.toDomainList(page.getContent()));
    }

    @Override
    public ProductCharge save(ProductCharge productCharge) {
        ChargeProductEntity entity = chargeProductMapper.toEntity(productCharge);
        entity = chargeProductJpaRepository.save(entity);
        return chargeProductMapper.toDomain(entity);
    }

    @Override
    public Optional<ProductCharge> find(Integer id) {
        return chargeProductJpaRepository.findById(id).map(chargeProductMapper::toDomain);
    }

    @Override
    public Integer delete(Integer id) {
        chargeProductJpaRepository.deleteById(id);

        return id;
    }
}
