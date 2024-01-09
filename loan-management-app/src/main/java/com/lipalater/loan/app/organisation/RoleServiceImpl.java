package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.organization.RoleService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.organisation.command.CreateRoleCommand;
import com.lipalater.loan.app.organisation.command.CreateRolePermissionCommand;
import com.lipalater.loan.app.organisation.command.DeleteRoleCommand;
import com.lipalater.loan.app.organisation.command.UpdateRoleCommand;
import com.lipalater.loan.app.organisation.command.UpdateRoleStatusCommand;
import com.lipalater.loan.app.organisation.executor.RoleSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.RoleQueryExecutor;
import com.lipalater.loan.domain.organisation.model.Role;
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
import com.lipalater.loan.infrastructure.organisation.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RoleServiceImpl implements RoleService {

  private final RoleSaveCmdExe roleSaveCmdExe;

  private final SynchronousCommandProcessingService<CreateRoleCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateRoleCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteRoleCommand, Result> delete;

  private final SynchronousCommandProcessingService<CreateRolePermissionCommand, Result> createPermission;

  private final SynchronousCommandProcessingService<UpdateRoleStatusCommand, Result> updateStatus;

  private final RoleQueryExecutor roleQueryExecutor;

  private final RoleMapper roleMapper;

  @Override
  public SingleResponse<Result> createRole(PostRoleRequest postRoleRequest) {
    return create.processAndLogCommand(
        new CreateRoleCommand(postRoleRequest));
  }

  @Override
  public SingleResponse<Result> updateRole(Long id, PutRoleRequest putRoleRequest) {
    return update.processAndLogCommand(
        new UpdateRoleCommand(id, putRoleRequest));
  }

  @Override
  public SingleResponse<RoleDetailDTO> detail(Long id) {
    return SingleResponse.of(roleMapper.toDetail(roleQueryExecutor.execute(id)));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(new DeleteRoleCommand(id));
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
  public SingleResponse<Result> savePermissions(Long id,
      PostRolePermissionRequest postRolePermissionRequest) {
    return createPermission.processAndLogCommand(
        new CreateRolePermissionCommand(id, postRolePermissionRequest));
  }

  @Override
  public SingleResponse<Result> changeStatus(Long id, PutRoleStatusRequest putRoleStatusRequest) {
    return updateStatus.processAndLogCommand(
        new UpdateRoleStatusCommand(id, putRoleStatusRequest));
  }
}
