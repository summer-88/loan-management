package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.loan.handler.ProductGroupQueryHandler;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductGrouopQueryHandlerImpl implements ProductGroupQueryHandler {

  private final ProductGroupRepository productGroupRepository;

  @Override
  public ProductGroup findById(Integer id) {
    return productGroupRepository.find(id).orElse(null);
  }

}
