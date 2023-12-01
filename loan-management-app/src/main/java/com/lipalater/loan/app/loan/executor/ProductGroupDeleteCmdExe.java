package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ProductGroupDeleteCmdExe {

  private final ProductGroupRepository productGroupRepository;

  public Integer execute(Integer id) {
    Assert.isTrue(!productGroupRepository.existsByParentId(id), "Please delete the children first");
    return productGroupRepository.delete(id);
  }
}
