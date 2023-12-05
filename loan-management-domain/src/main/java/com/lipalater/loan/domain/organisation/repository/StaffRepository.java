package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface StaffRepository extends BaseRepository<Staff, Long> {

  Staff findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
      Long officeId, String firstName, String lastName);

  PageResponse<Staff> findAll(StaffListQry staffListQry);

  List<Staff> findByOffice(StaffOfficeListQry staffOfficeListQry);
}
