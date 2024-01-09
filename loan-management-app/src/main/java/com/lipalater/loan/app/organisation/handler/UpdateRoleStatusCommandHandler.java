package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdateRoleStatusCommand;
import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.PutRoleStatusRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ROLE, action = ActionName.UPDATE_STATUS)
public class UpdateRoleStatusCommandHandler implements
    CommandSourceHandler<UpdateRoleStatusCommand, Result> {

  private final RoleRepository roleRepository;

  private final UserRoleRepository userRoleRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateRoleStatusCommand command) {
    PutRoleStatusRequest putRoleStatusRequest = command.getPutRoleStatusRequest();
    Role role = roleRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.ROLE, command.getId()));

    CommonStatus status = CommonStatus.valueOf(putRoleStatusRequest.getStatus());
    if (status.equals(CommonStatus.INACTIVE)) {
      Assert.isTrue(!userRoleRepository.existsByRoleId(role.getId()), "Role is in use");
    }

    role.setStatus(status);

    return SingleResponse.of(
        Result.builder().resourceId(roleRepository.save(role).getId()).build());
  }
}
