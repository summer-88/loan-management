package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface RoleQueryHandler {

    Role findById(Integer id);

    PageResponse<Role> findAll(RoleListQry roleListQry);
}
