package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Charge;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ChargeService {
    PageResponse<Charge> findByName(String name, PageQuery pageQuery);

    Integer save(Charge charge);

    Charge findById(Integer id);

    Integer delete(Integer id);
}
