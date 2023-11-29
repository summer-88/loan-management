package com.lipalater.loan.web.organization;

import com.lipalater.loan.api.organization.PermissionService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/permission")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class PermissionController {

  private final PermissionService permissionService;

  @GetMapping(value = "/")
  @Operation(summary = "findAllPermissions")
  public MultiResponse<PermissionDTO> findAllPermissions() {
    return permissionService.findAll();
  }
}
