package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface StaffQueryHandler {

  Staff findById(Long id);

  PageResponse<Staff> findAll(StaffListQry staffListQry);

  List<Staff> findByOffice(StaffOfficeListQry staffOfficeListQry);
}
