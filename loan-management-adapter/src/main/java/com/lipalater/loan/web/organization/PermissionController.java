package com.lipalater.loan.web.organization;

import com.lipalater.loan.api.organization.PermissionService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Permissions", description = "Permissions are used to define what a user can and cannot do within the system. Permissions are grouped into Roles and then assigned to users.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/permission")
public class PermissionController {

  private final PermissionService permissionService;

  @GetMapping(value = "/")
  @Operation(summary = "findAllPermissions")
  public MultiResponse<PermissionDTO> findAllPermissions() {
    return permissionService.findAll();
  }
}
