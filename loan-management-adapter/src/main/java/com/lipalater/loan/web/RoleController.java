package com.lipalater.loan.web;

import com.lipalater.loan.api.OrganizationRoleService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.RoleDTO;
import com.lipalater.loan.dto.organization.RoleListQry;
import com.lipalater.loan.dto.organization.RoleSaveCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/role")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class RoleController {

    private final OrganizationRoleService organizationRoleService;

    @PostMapping(value = "/save")
    public SingleResponse<Result> saveRole(@RequestBody RoleSaveCmd roleSaveCmd){
        return organizationRoleService.saveRole(roleSaveCmd);
    }

    @GetMapping(value = "/detail")
    public SingleResponse<RoleDTO> detail(@RequestParam Integer id) {
        return organizationRoleService.detail(id);
    }

    @DeleteMapping(value = "/delete")
    public SingleResponse<Result> delete(@RequestParam Integer id) {
        return organizationRoleService.delete(id);
    }

    @GetMapping(value = "/list")
    public PageResponse<RoleDTO> list(RoleListQry roleListQry) {
        return organizationRoleService.list(roleListQry);
    }
}
