package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import java.util.List;

public interface ProductGroupQueryHandler {

  ProductGroup findById(Integer id);

  List<ProductGroup> findList(ProductGroupListQry productGroupListQry);
}
