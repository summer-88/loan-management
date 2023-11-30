package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.ProductGroup;

public interface ProductGroupQueryHandler {

  ProductGroup findById(Integer id);
}
