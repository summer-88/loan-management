package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface OfficeRepository extends BaseRepository<Office, Integer> {
  Office findByNameIgnoreCase(String name);

  PageResponse<Office> findAll(OfficeListQry officeListQry);

  List<Office> findList();
}
