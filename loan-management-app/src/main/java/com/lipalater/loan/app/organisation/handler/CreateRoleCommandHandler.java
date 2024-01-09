package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreateRoleCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.PostRoleRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ROLE, action = ActionName.CREATE)
public class CreateRoleCommandHandler implements
    CommandSourceHandler<CreateRoleCommand, Result> {

  private final RoleRepository roleRepository;

  private final RoleMapper roleMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateRoleCommand command) {
    PostRoleRequest postRoleRequest = command.getPostRoleRequest();
    Role role = roleRepository.findByNameIgnoreCase(postRoleRequest.getName());
    Assert.isTrue(role == null, "Role already exists");

    return SingleResponse.of(Result.builder().resourceId(
            roleRepository.save(roleMapper.postRequestToDomain(postRoleRequest)).getId())
        .build());
  }
}
