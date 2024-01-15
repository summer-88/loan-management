package com.lipalater.loan.app.organisation.handler;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreateRolePermissionCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.domain.organisation.repository.RolePermissionRepository;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.PostRolePermissionRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ROLE, action = ActionName.SET_PERMISSIONS)
public class CreateRolePermissionCommandHandler implements
    CommandSourceHandler<CreateRolePermissionCommand, Result> {

  private final RoleRepository roleRepository;

  private final RolePermissionRepository rolePermissionRepository;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<Result> processCommand(CreateRolePermissionCommand command) {
    PostRolePermissionRequest postRolePermissionRequest = command.getPostRolePermissionRequest();
    Role role = roleRepository.find(command.getId()).orElse(null);
    Assert.notNull(role, "Role does not exist");

    rolePermissionRepository.deleteByRoleId(command.getId());

    if (CharSequenceUtil.isNotBlank(postRolePermissionRequest.getPermissionIds())) {
      rolePermissionRepository.saveAll(
          Arrays.stream(postRolePermissionRequest.getPermissionIds().split(","))
              .map(permissionId -> {
                    RolePermission rolePermission = new RolePermission();
                    rolePermission.setRoleId(command.getId());
                    rolePermission.setPermissionId(Long.parseLong(permissionId));
                    return rolePermission;
                  }
              ).toList());
    }

    return SingleResponse.of(Result.builder().resourceId(command.getId()).build());
  }
}
