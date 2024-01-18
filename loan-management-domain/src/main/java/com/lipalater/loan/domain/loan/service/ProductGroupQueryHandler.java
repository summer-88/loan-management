package com.lipalater.loan.domain.loan.service;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.dto.product.group.ProductGroupListQry;
import java.util.List;

public interface ProductGroupQueryHandler {

  ProductGroup findById(Long id);

  List<ProductGroup> findList(ProductGroupListQry productGroupListQry);
}
