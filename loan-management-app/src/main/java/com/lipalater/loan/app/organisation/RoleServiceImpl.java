package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.organization.RoleService;
import com.lipalater.loan.app.organisation.executor.RoleDeleteCmdExe;
import com.lipalater.loan.app.organisation.executor.RoleSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.RoleQueryExecutor;
import com.lipalater.loan.domain.organisation.model.Role;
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
import com.lipalater.loan.infrastracture.organisation.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RoleServiceImpl implements RoleService {

  private final RoleSaveCmdExe roleSaveCmdExe;

  private final RoleQueryExecutor roleQueryExecutor;

  private final RoleDeleteCmdExe roleDeleteCmdExe;

  private final RoleMapper roleMapper;

  @Override
  public SingleResponse<Result> saveRole(RoleSaveCmd roleSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(roleSaveCmdExe.execute(roleSaveCmd).getId()).build());
  }

  @Override
  public SingleResponse<RoleDetailDTO> detail(Long id) {
    return SingleResponse.of(roleMapper.toDetail(roleQueryExecutor.execute(id)));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return SingleResponse.of(Result.builder().resourceId(roleDeleteCmdExe.execute(id)).build());
  }

  @Override
  public PageResponse<RoleDTO> page(RoleListQry roleListQry) {
    PageResponse<Role> pageResponse = roleQueryExecutor.page(roleListQry);

    return PageResponse.of(roleMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public MultiResponse<RoleDTO> list(RoleListQry roleListQry) {
    return MultiResponse.of(roleMapper.toDTOList(roleQueryExecutor.list(roleListQry)));
  }

  @Override
  public SingleResponse<Result> savePermissions(RolePermissionSaveCmd rolePermissionSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(roleSaveCmdExe.savePermissions(rolePermissionSaveCmd).getId())
            .build());
  }

  @Override
  public SingleResponse<Result> changeStatus(RoleChangeStatusCmd roleChangeStatusCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(roleSaveCmdExe.changeStatus(roleChangeStatusCmd).getId())
            .build());
  }
}
