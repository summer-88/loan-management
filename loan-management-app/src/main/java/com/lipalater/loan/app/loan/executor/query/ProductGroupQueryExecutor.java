package com.lipalater.loan.app.loan.executor.query;

import com.lipalater.loan.domain.loan.handler.ProductGroupQueryHandler;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductGroupQueryExecutor {

  private final ProductGroupQueryHandler productGroupQueryHandler;

  public ProductGroup execute(Integer id) {
    return productGroupQueryHandler.findById(id);
  }

  public List<ProductGroup> list(ProductGroupListQry productGroupListQry) {
    return productGroupQueryHandler.findList(productGroupListQry);
  }
}
