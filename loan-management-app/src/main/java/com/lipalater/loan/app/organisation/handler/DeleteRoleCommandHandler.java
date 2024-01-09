package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.DeletePaymentTypeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ROLE, action = ActionName.DELETE)
public class DeleteRoleCommandHandler implements
    CommandSourceHandler<DeletePaymentTypeCommand, Result> {

  private final RoleRepository roleRepository;

  private final UserRoleRepository userRoleRepository;

  @Override
  public SingleResponse<Result> processCommand(DeletePaymentTypeCommand command) {
    Role role = roleRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.ROLE, command.getId()));

    Assert.isTrue(!userRoleRepository.existsByRoleId(command.getId()), "Role is in use");

    roleRepository.delete(role.getId());

    return SingleResponse.of(Result.builder().resourceId(role.getId()).build());
  }
}
