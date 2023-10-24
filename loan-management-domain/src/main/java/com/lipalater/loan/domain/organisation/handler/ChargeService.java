package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Charge;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface ChargeService {
    PageResponse<Charge> findByName(String name, PageQuery pageQuery);

    SingleResponse<Integer> save(Charge charge);

    SingleResponse<Charge> findById(Integer id);

    SingleResponse<Integer> delete(Integer id);
}
