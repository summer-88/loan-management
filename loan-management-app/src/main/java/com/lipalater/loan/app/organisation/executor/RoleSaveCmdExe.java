package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.RoleMapper;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class RoleSaveCmdExe {

    private final RoleRepository roleRepository;

    private final RoleMapper roleMapper;

    public SingleResponse<Result> execute(RoleSaveCmd roleSaveCmd) {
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

        return SingleResponse.of(Result.builder().resourceId(roleRepository.save(roleMapper.cmdToDomain(roleSaveCmd)).getId()).build());
    }
}
