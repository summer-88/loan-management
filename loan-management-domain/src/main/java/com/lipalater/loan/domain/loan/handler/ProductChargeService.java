package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ProductChargeService {
    PageResponse<ProductCharge> findByName(String name, PageQuery pageQuery);

    Integer save(ProductCharge ProductCharge);

    ProductCharge findById(Integer id);

    Integer delete(Integer id);
}
