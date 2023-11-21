package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;

import java.util.List;

public interface RoleRepository extends BaseRepository<Role,Integer> {

    Role findByNameIgnoreCase(String name);

    PageResponse<Role> findAll(RoleListQry roleListQry);

    List<Role> findList(RoleListQry roleListQry);
}
