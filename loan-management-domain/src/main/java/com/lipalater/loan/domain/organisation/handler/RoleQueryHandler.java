package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;

import java.util.List;

public interface RoleQueryHandler {

    Role findById(Integer id);

    PageResponse<Role> findAll(RoleListQry roleListQry);

    List<Role> findList(RoleListQry roleListQry);
}
