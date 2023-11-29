package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.OfficeQueryHandler;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OfficeQueryExecutor {

  private final OfficeQueryHandler officeQueryHandler;

  public Office execute(Integer id) {
    return officeQueryHandler.findById(id);
  }

  public PageResponse<Office> page(OfficeListQry officeListQry) {
    return officeQueryHandler.findAll(officeListQry);
  }

  public List<Office> list() {
    return officeQueryHandler.findList();
  }
}
