package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.PostRolePermissionRequest;
import com.lipalater.loan.dto.organization.role.PostRoleRequest;
import com.lipalater.loan.dto.organization.role.PutRoleRequest;
import com.lipalater.loan.dto.organization.role.PutRoleStatusRequest;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface RoleService {

  SingleResponse<Result> createRole(PostRoleRequest postRoleRequest);

  SingleResponse<Result> updateRole(Long id, PutRoleRequest putRoleRequest);

  SingleResponse<RoleDetailDTO> detail(Long id);

  SingleResponse<Result> delete(Long id);

  PageResponse<RoleDTO> page(RoleListQry roleListQry);

  MultiResponse<RoleDTO> list(RoleListQry roleListQry);

  SingleResponse<Result> savePermissions(Long id,
      PostRolePermissionRequest postRolePermissionRequest);

  SingleResponse<Result> changeStatus(Long id, PutRoleStatusRequest putRoleStatusRequest);
}
