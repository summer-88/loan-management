package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.repository.ChargeProductRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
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
public class ChargeProductRepositoryImpl implements ChargeProductRepository {

  private final ChargeProductJpaRepository chargeProductJpaRepository;

  private final PageUtils pageUtils;

  @Override
  public PageResponse<ChargeProduct> findByName(String name, PageQuery pageQuery) {
    Page<ChargeProduct> page;

    if (StringUtils.hasText(name)) {
      page = chargeProductJpaRepository.findAll(pageUtils.getPageRequest(pageQuery));
    } else {
      page = chargeProductJpaRepository.findByName(name, pageUtils.getPageRequest(pageQuery));
    }

    return pageUtils.getPageResponse(page, page.getContent());
  }

  @Override
  public List<ChargeProduct> findAll() {
    return chargeProductJpaRepository.findAll();
  }

  @Override
  public ChargeProduct save(ChargeProduct productCharge) {
    return chargeProductJpaRepository.save(productCharge);
  }

  @Override
  public Optional<ChargeProduct> find(Long id) {
    return chargeProductJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    chargeProductJpaRepository.deleteById(id);
    return id;
  }
}
