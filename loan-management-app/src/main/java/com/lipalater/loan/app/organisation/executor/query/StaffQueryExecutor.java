package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.StaffQueryHandler;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StaffQueryExecutor {

  private final StaffQueryHandler staffQueryHandler;

  public Staff execute(Long id) {
    return staffQueryHandler.findById(id);
  }

  public PageResponse<Staff> page(StaffListQry staffListQry) {
    return staffQueryHandler.findAll(staffListQry);
  }

  public List<Staff> findByOffice(StaffOfficeListQry staffOfficeListQry) {
    return staffQueryHandler.findByOffice(staffOfficeListQry);
  }
}
