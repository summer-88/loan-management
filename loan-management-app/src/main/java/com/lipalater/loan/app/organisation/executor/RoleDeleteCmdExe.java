package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class RoleDeleteCmdExe {

    private final RoleRepository roleRepository;

    private final UserRoleRepository userRoleRepository;

    public Integer execute(Integer id) {
        Assert.isTrue(!userRoleRepository.existsByRoleId(id), "Role is in use");
        return roleRepository.delete(id);
    }
}
