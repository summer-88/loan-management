package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.handler.RoleService;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.RoleSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.RoleMapper;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class RoleSaveCmdExe {
    private final RoleService roleService;

    private final RoleMapper roleMapper;

    public SingleResponse<Result> execute(RoleSaveCmd roleSaveCmd) {
        DataValidator dataValidator = DataValidator
                .forData(roleSaveCmd)
                .addValidator(p -> {
                    if (p.getId() != null) {
                        if (!p.getStatus().equalsIgnoreCase(CommonStatus.INACTIVE.toString())) {
                            return Either.right("Role status error");
                        }

                        Role role = roleService.findById(p.getId());

                        if (!role.getStatus().equals(CommonStatus.INACTIVE)) {
                            return Either.right("Only inactive status can be edited");
                        }

                        if (!p.getName().equalsIgnoreCase(role.getName())) {
                            Role roleExist = roleService.findByName(p.getName());
                            if (roleExist != null) {
                                return Either.right("Role name already exists");
                            }
                        }
                    } else {
                        Role role = roleService.findByName(p.getName());
                        if (role != null) {
                            return Either.right("Role name already exists");
                        }
                    }

                    return Either.left(Boolean.TRUE);
                })
                ;

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        return SingleResponse.of(Result.builder().resourceId(roleService.save(roleMapper.cmdToDomain(roleSaveCmd))).build());
    }
}
