package com.lipalater.loan.app.organisation.service;

import com.lipalater.loan.api.organization.StaffService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.organisation.command.CreateStaffCommand;
import com.lipalater.loan.app.organisation.command.UpdateStaffCommand;
import com.lipalater.loan.app.organisation.executor.StaffQueryExecutor;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.staff.PostStaffRequest;
import com.lipalater.loan.dto.organization.staff.PutStaffRequest;
import com.lipalater.loan.dto.organization.staff.StaffDTO;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.StaffMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StaffServiceImpl implements StaffService {

  private final SynchronousCommandProcessingService<CreateStaffCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateStaffCommand, Result> update;

  private final StaffQueryExecutor staffQueryExecutor;

  private final StaffMapper staffMapper;

  @Override
  public SingleResponse<Result> createStaff(PostStaffRequest postStaffRequest) {
    return create.processAndLogCommand(
        new CreateStaffCommand(postStaffRequest));
  }

  @Override
  public SingleResponse<Result> updateStaff(Long id, PutStaffRequest putStaffRequest) {
    return update.processAndLogCommand(
        new UpdateStaffCommand(id, putStaffRequest));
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
