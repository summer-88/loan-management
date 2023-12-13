package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.RoleChangeStatusCmd;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.organization.role.RolePermissionSaveCmd;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface RoleService {

  SingleResponse<Result> saveRole(RoleSaveCmd roleSaveCmd);

  SingleResponse<RoleDetailDTO> detail(Long id);

  SingleResponse<Result> delete(Long id);

  PageResponse<RoleDTO> page(RoleListQry roleListQry);

  MultiResponse<RoleDTO> list(RoleListQry roleListQry);

  SingleResponse<Result> savePermissions(RolePermissionSaveCmd rolePermissionSaveCmd);

  SingleResponse<Result> changeStatus(RoleChangeStatusCmd roleChangeStatusCmd);
}
