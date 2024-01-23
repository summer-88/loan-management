package com.lipalater.loan.domain.loan.service.impl;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.domain.loan.service.ProductGroupQueryHandler;
import com.lipalater.loan.dto.product.group.ProductGroupListQry;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductGroupQueryHandlerImpl implements ProductGroupQueryHandler {

  private final ProductGroupRepository productGroupRepository;

  @Override
  public ProductGroup findById(Long id) {
    return productGroupRepository.find(id).orElse(null);
  }

  @Override
  public List<ProductGroup> findList(ProductGroupListQry productGroupListQry) {
    return productGroupRepository.findList(productGroupListQry);
  }
}
