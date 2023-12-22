package com.lipalater.loan.app.organisation.executor;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.domain.organisation.repository.RolePermissionRepository;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.dto.organization.role.RoleChangeStatusCmd;
import com.lipalater.loan.dto.organization.role.RolePermissionSaveCmd;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.infrastructure.organisation.mapper.RoleMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Component
public class RoleSaveCmdExe {

  private final RoleRepository roleRepository;

  private final RolePermissionRepository rolePermissionRepository;

  private final RoleMapper roleMapper;

  private final UserRoleRepository userRoleRepository;

  public Role execute(RoleSaveCmd roleSaveCmd) {
    Role role = roleRepository.findByNameIgnoreCase(roleSaveCmd.getName());

    if (roleSaveCmd.getId() == null) {
      Assert.isTrue(role == null, "Role already exists");
    } else {
      Role exist = roleRepository.find(roleSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(role == null || role.getId().equals(exist.getId()),
          "Role already exists");
    }

    return roleRepository.save(roleMapper.cmdToDomain(roleSaveCmd));
  }

  @Transactional(rollbackFor = Exception.class)
  public Role savePermissions(RolePermissionSaveCmd rolePermissionSaveCmd) {
    Role role = roleRepository.find(rolePermissionSaveCmd.getRoleId()).orElse(null);
    Assert.notNull(role, "Role does not exist");

    rolePermissionRepository.deleteByRoleId(rolePermissionSaveCmd.getRoleId());

    if (CharSequenceUtil.isNotBlank(rolePermissionSaveCmd.getPermissionIds())) {
      rolePermissionRepository.saveAll(
          Arrays.stream(rolePermissionSaveCmd.getPermissionIds().split(","))
              .map(permissionId -> RolePermission.builder()
                  .roleId(rolePermissionSaveCmd.getRoleId())
                  .permissionId(Long.parseLong(permissionId))
                  .build()
              ).toList());
    }

    return role;
  }

  public Role changeStatus(RoleChangeStatusCmd roleChangeStatusCmd) {
    Role role = roleRepository.find(roleChangeStatusCmd.getRoleId())
        .orElseThrow(() -> new NotFoundException("id not found"));

    CommonStatus status = CommonStatus.valueOf(roleChangeStatusCmd.getStatus());
    if (status.equals(CommonStatus.INACTIVE)) {
      Assert.isTrue(!userRoleRepository.existsByRoleId(role.getId()), "Role is in use");
    }

    role.setStatus(status);

    return roleRepository.save(role);
  }
}
