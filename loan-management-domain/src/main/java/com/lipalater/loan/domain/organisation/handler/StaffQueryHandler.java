package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface StaffQueryHandler {

  Staff findById(Integer id);

  PageResponse<Staff> findAll(StaffListQry staffListQry);

  List<Staff> findByOfficeId(Integer officeId);
}
