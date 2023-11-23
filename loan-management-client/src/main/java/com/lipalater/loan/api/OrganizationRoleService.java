package com.lipalater.loan.api;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.organization.role.RolePermissionSaveCmd;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface OrganizationRoleService {
    SingleResponse<Result> saveRole(RoleSaveCmd roleSaveCmd);

    SingleResponse<RoleDetailDTO> detail(Integer id);

    SingleResponse<Result> delete(Integer id);

    PageResponse<RoleDTO> page(RoleListQry roleListQry);

    MultiResponse<RoleDTO> list(RoleListQry roleListQry);

    SingleResponse<Result> savePermissions(RolePermissionSaveCmd rolePermissionSaveCmd);
}
