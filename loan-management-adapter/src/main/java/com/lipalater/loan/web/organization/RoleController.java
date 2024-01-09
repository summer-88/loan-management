package com.lipalater.loan.web.organization;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.organization.RoleService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.PostRolePermissionRequest;
import com.lipalater.loan.dto.organization.role.PostRoleRequest;
import com.lipalater.loan.dto.organization.role.PutRoleRequest;
import com.lipalater.loan.dto.organization.role.PutRoleStatusRequest;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.organization.role.RoleQry;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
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

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createRole")
  public SingleResponse<Result> createRole(
      @RequestBody @Validated PostRoleRequest postRoleRequest) {
    return roleService.createRole(postRoleRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updateRole")
  public SingleResponse<Result> updateRole(@PathVariable("id") Long id,
      @RequestBody @Validated PutRoleRequest putRoleRequest) {
    return roleService.updateRole(id, putRoleRequest);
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

  @PostMapping(value = "/permissions/{id}")
  @Operation(summary = "setPermissions")
  public SingleResponse<Result> setPermissions(@PathVariable("id") Long id,
      @RequestBody @Validated PostRolePermissionRequest postRolePermissionRequest) {
    return roleService.savePermissions(id, postRolePermissionRequest);
  }

  @PutMapping(value = "/changeStatus/{id}")
  @Operation(summary = "changeStatus")
  public SingleResponse<Result> changeStatus(@PathVariable("id") Long id,
      @RequestBody @Validated PutRoleStatusRequest putRoleStatusRequest) {
    return roleService.changeStatus(id, putRoleStatusRequest);
  }
}
