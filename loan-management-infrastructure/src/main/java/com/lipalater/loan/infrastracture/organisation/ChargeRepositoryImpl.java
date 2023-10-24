package com.lipalater.loan.infrastracture.organisation;

import cn.hutool.core.util.StrUtil;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Charge;
import com.lipalater.loan.domain.organisation.repository.ChargeRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.organisation.entity.ChargeEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.ChargeMapper;
import com.lipalater.loan.infrastracture.organisation.repository.ChargeJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class ChargeRepositoryImpl implements ChargeRepository {

    private final ChargeJpaRepository chargeJpaRepository;

    private final ChargeMapper chargeMapper;

    private final PageUtil pageUtil;

    @Override
    public PageResponse<Charge> findByName(String name, PageQuery pageQuery) {
        Page<ChargeEntity> page;

        if (StrUtil.isBlank(name)) {
            page = chargeJpaRepository.findAll(pageUtil.getPageRequest(pageQuery));
        } else {
            page = chargeJpaRepository.findByName(name, pageUtil.getPageRequest(pageQuery));
        }

        return pageUtil.getPageResponse(page, chargeMapper.toDomainList(page.getContent()));
    }

    @Override
    public Charge save(Charge charge) {
        ChargeEntity entity = chargeMapper.toEntity(charge);
        entity = chargeJpaRepository.save(entity);
        return chargeMapper.toDomain(entity);
    }

    @Override
    public Charge find(Integer id) {
        return chargeJpaRepository.findById(id).map(chargeMapper::toDomain)
                .orElseThrow(() -> ExceptionFactory.notFound("Charge", id));
    }

    @Override
    public Integer delete(Integer id) {
        chargeJpaRepository.deleteById(id);

        return id;
    }
}
