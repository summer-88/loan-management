package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanChargeProductRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.loan.entity.ChargeProductEntity;
import com.lipalater.loan.infrastructure.loan.mapper.ChargeProductMapper;
import com.lipalater.loan.infrastructure.loan.repository.ChargeProductJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
@Repository
public class LoanChargeProductRepositoryImpl implements LoanChargeProductRepository {

  private final ChargeProductJpaRepository chargeProductJpaRepository;

  private final ChargeProductMapper chargeProductMapper;

  private final PageUtils pageUtils;

  @Override
  public PageResponse<ChargeProduct> findByName(String name, PageQuery pageQuery) {
    Page<ChargeProductEntity> page;

    if (StringUtils.hasText(name)) {
      page = chargeProductJpaRepository.findAll(pageUtils.getPageRequest(pageQuery));
    } else {
      page = chargeProductJpaRepository.findByName(name, pageUtils.getPageRequest(pageQuery));
    }

    return pageUtils.getPageResponse(page, chargeProductMapper.toDomainList(page.getContent()));
  }

  @Override
  public List<ChargeProduct> findAll() {
    return chargeProductMapper.toDomainList(chargeProductJpaRepository.findAll());
  }

  @Override
  public ChargeProduct save(ChargeProduct productCharge) {
    ChargeProductEntity entity = chargeProductMapper.toEntity(productCharge);
    entity = chargeProductJpaRepository.save(entity);
    chargeProductMapper.updateDomain(entity, productCharge);
    return productCharge;
  }

  @Override
  public Optional<ChargeProduct> find(Long id) {
    return chargeProductJpaRepository.findById(id).map(chargeProductMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    chargeProductJpaRepository.deleteById(id);

    return id;
  }
}
