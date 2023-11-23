package com.lipalater.loan.api;

import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.dto.shared.MultiResponse;

public interface PermissionService {

  MultiResponse<PermissionDTO> findAll();
}
