package com.lipalater.loan.api;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.RoleDTO;
import com.lipalater.loan.dto.organization.RoleListQry;
import com.lipalater.loan.dto.organization.RoleSaveCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface OrganizationRoleService {
    SingleResponse<Result> saveRole(RoleSaveCmd roleSaveCmd);

    SingleResponse<RoleDTO> detail(Integer id);

    SingleResponse<Result> delete(Integer id);

    PageResponse<RoleDTO> list(RoleListQry roleListQry);
}
