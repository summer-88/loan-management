package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface RoleService {
    Role findById(Integer id);

    Role findByName(String name);

    Integer save(Role role);

    Integer delete(Integer id);

    PageResponse<Role> findAll(RoleListQry roleListQry);
}
