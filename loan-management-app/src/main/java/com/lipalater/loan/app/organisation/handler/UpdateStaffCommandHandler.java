package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdateStaffCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.repository.StaffRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.staff.PutStaffRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.StaffMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.STAFF, action = ActionName.UPDATE)
public class UpdateStaffCommandHandler implements
    CommandSourceHandler<UpdateStaffCommand, Result> {

  private final StaffRepository staffRepository;

  private final StaffMapper staffMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateStaffCommand command) {
    PutStaffRequest putStaffRequest = command.getPutStaffRequest();
    Staff staff = staffRepository.findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
        putStaffRequest.getOfficeId(), putStaffRequest.getFirstName(),
        putStaffRequest.getLastName());
    Staff exist = staffRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.STAFF, command.getId()));
    Assert.isTrue(staff == null || staff.getId().equals(exist.getId()),
        "Staff already exists");

    Staff domain = staffMapper.putRequestToDomain(putStaffRequest);
    domain.setId(command.getId());
    return SingleResponse.of(
        Result.builder().resourceId(staffRepository.save(domain).getId()).build());
  }
}
