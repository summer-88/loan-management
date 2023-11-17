package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface RoleService {
    SingleResponse<Role> findById(Integer id);

    SingleResponse<Role> findByName(String name);

    SingleResponse<Integer> save(Role role);

    SingleResponse<Integer> delete(Integer id);

    PageResponse<Role> findAll(RoleListQry roleListQry);
}
