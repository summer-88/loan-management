package com.lipalater.loan.web.organization;

import com.lipalater.loan.api.organization.RoleService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.RoleAddCmd;
import com.lipalater.loan.dto.organization.role.RoleChangeStatusCmd;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.organization.role.RolePermissionSaveCmd;
import com.lipalater.loan.dto.organization.role.RoleQry;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Roles", description = "Roles are used to group permissions together. Roles are then assigned to users.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/role")
public class RoleController {

  private final RoleService roleService;

  @GetMapping(value = "/list")
  @Operation(summary = "getRoleList")
  public MultiResponse<RoleDTO> getRoleList(RoleQry roleQry) {
    return roleService.list(RoleListQry.builder().status(roleQry.getStatus()).build());
  }

  @PostMapping(value = "")
  @Operation(summary = "addRole")
  public SingleResponse<Result> addRole(@RequestBody @Validated RoleAddCmd roleAddCmd) {
    return roleService.saveRole(roleAddCmd);
  }

  @PutMapping(value = "")
  @Operation(summary = "editRole")
  public SingleResponse<Result> editRole(
      @RequestBody @Validated({Update.class}) RoleSaveCmd roleSaveCmd) {
    return roleService.saveRole(roleSaveCmd);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getRoleDetail")
  public SingleResponse<RoleDetailDTO> getRoleDetail(@PathVariable("id") Long id) {
    return roleService.detail(id);
  }

  @DeleteMapping(value = "/{id}")
  @Operation(summary = "deleteRole")
  public SingleResponse<Result> deleteRole(@PathVariable("id") Long id) {
    return roleService.delete(id);
  }

  @GetMapping(value = "")
  @Operation(summary = "getRolePage")
  public PageResponse<RoleDTO> getRolePage(RoleListQry roleListQry) {
    return roleService.page(roleListQry);
  }

  @PostMapping(value = "/setPermissions")
  @Operation(summary = "setPermissions")
  public SingleResponse<Result> setPermissions(
      @RequestBody @Validated RolePermissionSaveCmd rolePermissionSaveCmd) {
    return roleService.savePermissions(rolePermissionSaveCmd);
  }

  @PutMapping(value = "/changeStatus")
  @Operation(summary = "changeStatus")
  public SingleResponse<Result> changeStatus(
      @RequestBody @Validated RoleChangeStatusCmd roleChangeStatusCmd) {
    return roleService.changeStatus(roleChangeStatusCmd);
  }
}
