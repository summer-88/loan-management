package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreateStaffCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.repository.StaffRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.staff.PostStaffRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.StaffMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.STAFF, action = ActionName.CREATE)
public class CreateStaffCommandHandler implements
    CommandSourceHandler<CreateStaffCommand, Result> {

  private final StaffRepository staffRepository;

  private final StaffMapper staffMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateStaffCommand command) {
    PostStaffRequest postStaffRequest = command.getPostStaffRequest();

    Staff staff = staffRepository.findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
        postStaffRequest.getOfficeId(), postStaffRequest.getFirstName(),
        postStaffRequest.getLastName());

    Assert.isTrue(staff == null, "Staff already exists");

    return SingleResponse.of(Result.builder().resourceId(
            staffRepository.save(staffMapper.postRequestToDomain(postStaffRequest)).getId())
        .build());
  }
}
