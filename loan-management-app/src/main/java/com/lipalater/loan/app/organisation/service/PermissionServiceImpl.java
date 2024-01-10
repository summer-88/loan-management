package com.lipalater.loan.app.organisation.service;

import com.lipalater.loan.api.organization.PermissionService;
import com.lipalater.loan.app.organisation.executor.PermissionQueryExecutor;
import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.PermissionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PermissionServiceImpl implements PermissionService {

  private final PermissionMapper permissionMapper;

  private final PermissionQueryExecutor permissionQueryExecutor;

  @Override
  public MultiResponse<PermissionDTO> findAll() {
    return MultiResponse.of(permissionMapper.toDTOList(permissionQueryExecutor.findAll()));
  }

}
