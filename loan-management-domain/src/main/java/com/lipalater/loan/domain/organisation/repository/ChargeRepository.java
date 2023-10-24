package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Charge;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface ChargeRepository extends BaseRepository<Charge,Integer> {

    PageResponse<Charge> findByName(String name, PageQuery pageQuery);


}
