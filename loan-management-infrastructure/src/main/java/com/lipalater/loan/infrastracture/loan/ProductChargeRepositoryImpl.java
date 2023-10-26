package com.lipalater.loan.infrastracture.loan;

import cn.hutool.core.util.StrUtil;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.domain.loan.repository.ProductChargeRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.loan.entity.ProductChargeEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ProductChargeMapper;
import com.lipalater.loan.infrastracture.loan.repository.ProductChargeJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class ProductChargeRepositoryImpl implements ProductChargeRepository {

    private final ProductChargeJpaRepository productChargeJpaRepository;

    private final ProductChargeMapper productChargeMapper;

    private final PageUtils pageUtils;

    @Override
    public PageResponse<ProductCharge> findByName(String name, PageQuery pageQuery) {
        Page<ProductChargeEntity> page;

        if (StrUtil.isBlank(name)) {
            page = productChargeJpaRepository.findAll(pageUtils.getPageRequest(pageQuery));
        } else {
            page = productChargeJpaRepository.findByName(name, pageUtils.getPageRequest(pageQuery));
        }

        return pageUtils.getPageResponse(page, productChargeMapper.toDomainList(page.getContent()));
    }

    @Override
    public ProductCharge save(ProductCharge ProductCharge) {
        ProductChargeEntity entity = productChargeMapper.toEntity(ProductCharge);
        entity = productChargeJpaRepository.save(entity);
        return productChargeMapper.toDomain(entity);
    }

    @Override
    public ProductCharge find(Integer id) {
        return productChargeJpaRepository.findById(id).map(productChargeMapper::toDomain)
                .orElseThrow(() -> ExceptionFactory.notFound("ProductCharge", id));
    }

    @Override
    public Integer delete(Integer id) {
        productChargeJpaRepository.deleteById(id);

        return id;
    }
}
