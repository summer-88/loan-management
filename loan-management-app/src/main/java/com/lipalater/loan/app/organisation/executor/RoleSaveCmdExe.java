package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.domain.organisation.repository.RolePermissionRepository;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.role.RolePermissionSaveCmd;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.infrastracture.organisation.mapper.RoleMapper;
import io.vavr.control.Either;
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

    public Role execute(RoleSaveCmd roleSaveCmd) {
        DataValidator dataValidator = DataValidator
                .forData(roleSaveCmd)
                .addValidator(p -> {
                    if (p.getId() != null) {
                        Role role = roleRepository.find(p.getId()).orElse(null);
                        if (role == null) {
                            return Either.right("Role does not exist");
                        }

                        if (!p.getName().equalsIgnoreCase(role.getName())) {
                            Role roleExist = roleRepository.findByNameIgnoreCase(p.getName());
                            if (roleExist != null) {
                                return Either.right("Role name already exists");
                            }
                        }
                    } else {
                        Role role = roleRepository.findByNameIgnoreCase(p.getName());
                        if (role != null){
                            return Either.right("Role name already exists");
                        }
                    }

                    return Either.left(Boolean.TRUE);
                })
                ;

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        return roleRepository.save(roleMapper.cmdToDomain(roleSaveCmd));
    }

    @Transactional(rollbackFor = Exception.class)
    public Role savePermissions(RolePermissionSaveCmd rolePermissionSaveCmd) {
        Role role = roleRepository.find(rolePermissionSaveCmd.getRoldId()).orElse(null);
        Assert.notNull(role, "Role does not exist");

        rolePermissionRepository.deleteByRoleId(rolePermissionSaveCmd.getRoldId());

        rolePermissionRepository.saveAll(Arrays.asList(rolePermissionSaveCmd.getPermissionIds().split(","))
            .stream().map(permissionId -> RolePermission.builder()
                .roleId(rolePermissionSaveCmd.getRoldId())
                .permissionId(Integer.parseInt(permissionId))
                .build()
            ).toList());

        return role;
    }
}
