package com.lipalater.loan.infrastracture.loan.service;

import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.loan.entity.LoanChargeProductEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ChargeProductMapper;
import com.lipalater.loan.infrastracture.loan.repository.LoanChargeProductJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
@Repository
public class LoanChargeProductRepositoryImpl implements LoanChargeProductRepository {

  private final LoanChargeProductJpaRepository loanChargeProductJpaRepository;

  private final ChargeProductMapper chargeProductMapper;

  private final PageUtils pageUtils;

  @Override
  public PageResponse<LoanChargeProduct> findByName(String name, PageQuery pageQuery) {
    Page<LoanChargeProductEntity> page;

    if (StringUtils.hasText(name)) {
      page = loanChargeProductJpaRepository.findAll(pageUtils.getPageRequest(pageQuery));
    } else {
      page = loanChargeProductJpaRepository.findByName(name, pageUtils.getPageRequest(pageQuery));
    }

    return pageUtils.getPageResponse(page, chargeProductMapper.toDomainList(page.getContent()));
  }

  @Override
  public LoanChargeProduct save(LoanChargeProduct productCharge) {
    LoanChargeProductEntity entity = chargeProductMapper.toEntity(productCharge);
    entity = loanChargeProductJpaRepository.save(entity);
    return chargeProductMapper.toDomain(entity);
  }

  @Override
  public Optional<LoanChargeProduct> find(Long id) {
    return loanChargeProductJpaRepository.findById(id).map(chargeProductMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    loanChargeProductJpaRepository.deleteById(id);

    return id;
  }
}
