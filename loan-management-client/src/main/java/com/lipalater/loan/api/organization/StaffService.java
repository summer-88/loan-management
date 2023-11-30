package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.staff.StaffDTO;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface StaffService {

  SingleResponse<Result> saveStaff(StaffSaveCmd staffSaveCmd);

  SingleResponse<StaffDTO> findById(Integer id);

  PageResponse<StaffDTO> page(StaffListQry staffListQry);

  MultiResponse<StaffDTO> getOfficeStaffList(Integer officeId);
}
