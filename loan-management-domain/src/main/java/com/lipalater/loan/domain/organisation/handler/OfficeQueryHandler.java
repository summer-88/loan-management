package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface OfficeQueryHandler {

  Office findById(Integer id);

  PageResponse<Office> findAll(OfficeListQry officeListQry);

  List<Office> findList();
}
