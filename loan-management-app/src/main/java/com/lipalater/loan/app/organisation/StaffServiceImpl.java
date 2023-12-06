package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.organization.StaffService;
import com.lipalater.loan.app.organisation.executor.StaffSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.StaffQueryExecutor;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.staff.StaffDTO;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.organization.staff.StaffSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.StaffMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StaffServiceImpl implements StaffService {

  private final StaffSaveCmdExe staffSaveCmdExe;

  private final StaffQueryExecutor staffQueryExecutor;

  private final StaffMapper staffMapper;

  @Override
  public SingleResponse<Result> saveStaff(StaffSaveCmd staffSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(staffSaveCmdExe.execute(staffSaveCmd).getId()).build());
  }

  @Override
  public SingleResponse<StaffDTO> findById(Long id) {
    return SingleResponse.of(staffMapper.toDTO(staffQueryExecutor.execute(id)));
  }

  @Override
  public PageResponse<StaffDTO> page(StaffListQry staffListQry) {
    PageResponse<Staff> pageResponse = staffQueryExecutor.page(staffListQry);

    return PageResponse.of(staffMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public MultiResponse<StaffDTO> getOfficeStaffList(StaffOfficeListQry staffOfficeListQry) {
    return MultiResponse.of(
        staffMapper.toDTOList(staffQueryExecutor.findByOffice(staffOfficeListQry)));
  }
}
