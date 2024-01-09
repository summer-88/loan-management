package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdateRoleCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.PutRoleRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ROLE, action = ActionName.UPDATE)
public class UpdateRoleCommandHandler implements
    CommandSourceHandler<UpdateRoleCommand, Result> {

  private final RoleRepository roleRepository;

  private final RoleMapper roleMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateRoleCommand command) {
    PutRoleRequest putRoleRequest = command.getPutRoleRequest();
    Role role = roleRepository.findByNameIgnoreCase(putRoleRequest.getName());

    Role exist = roleRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.ROLE, command.getId()));
    Assert.isTrue(role == null || role.getId().equals(exist.getId()),
        "Role already exists");

    Role domain = roleMapper.putRequestToDomain(putRoleRequest);
    domain.setId(command.getId());
    return SingleResponse.of(
        Result.builder().resourceId(roleRepository.save(domain).getId()).build());
  }
}
