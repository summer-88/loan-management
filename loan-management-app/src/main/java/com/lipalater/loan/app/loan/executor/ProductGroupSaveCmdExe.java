package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.dto.loan.group.ProductGroupSaveCmd;
import com.lipalater.loan.infrastracture.loan.mapper.ProductGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ProductGroupSaveCmdExe {

  private final ProductGroupRepository productGroupRepository;

  private final ProductGroupMapper productGroupMapper;

  public ProductGroup execute(ProductGroupSaveCmd productGroupSaveCmd) {
    ProductGroup productGroup = productGroupRepository.findByNameIgnoreCase(
        productGroupSaveCmd.getName());

    if (productGroupSaveCmd.getId() == null) {
      Assert.isTrue(productGroup == null, "Product group already exists");
    } else {
      ProductGroup exist = productGroupRepository.find(productGroupSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(
          productGroup == null || productGroup.getId().equals(exist.getId()),
          "Product group already exists");
    }

    return productGroupRepository.save(productGroupMapper.cmdToDomain(productGroupSaveCmd));
  }
}
