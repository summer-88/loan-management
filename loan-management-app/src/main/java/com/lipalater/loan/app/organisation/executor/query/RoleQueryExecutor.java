package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleQueryExecutor {

    private final RoleRepository roleRepository;

    public Role execute(Integer id) {
        return roleRepository.find(id).orElse(null);
    }

    public PageResponse<Role> list(RoleListQry roleListQry) {
        return roleRepository.findAll(roleListQry);
    }
}
