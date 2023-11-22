package com.lipalater.loan.web;

import com.lipalater.loan.api.OrganizationRoleService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.organization.role.RoleQry;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/role")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class RoleController {

    private final OrganizationRoleService organizationRoleService;

    @PostMapping(value = "/save")
    @Operation(summary = "saveRoleInfo")
    public SingleResponse<Result> saveRole(@RequestBody @Validated RoleSaveCmd roleSaveCmd){
        return organizationRoleService.saveRole(roleSaveCmd);
    }

    @GetMapping(value = "/detail")
    @Operation(summary = "getRoleDetail")
    public SingleResponse<RoleDTO> detail(@RequestParam Integer id) {
        return organizationRoleService.detail(id);
    }

    @DeleteMapping(value = "/delete")
    @Operation(summary = "deleteRole")
    public SingleResponse<Result> delete(@RequestParam Integer id) {
        return organizationRoleService.delete(id);
    }

    @GetMapping(value = "/page")
    @Operation(summary = "getRolePage")
    public PageResponse<RoleDTO> page(RoleListQry roleListQry) {
        return organizationRoleService.page(roleListQry);
    }

    @GetMapping(value = "/list")
    @Operation(summary = "getRoleList")
    public MultiResponse<RoleDTO> list(RoleQry roleQry) {
        return organizationRoleService.list(RoleListQry.builder().status(roleQry.getStatus()).build());
    }
}
