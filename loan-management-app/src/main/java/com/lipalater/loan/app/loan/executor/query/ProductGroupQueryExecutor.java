package com.lipalater.loan.app.loan.executor.query;

import com.lipalater.loan.domain.loan.handler.ProductGroupQueryHandler;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductGroupQueryExecutor {

  private final ProductGroupQueryHandler productGroupQueryHandler;

  public ProductGroup execute(Integer id) {
    return productGroupQueryHandler.findById(id);
  }
}
