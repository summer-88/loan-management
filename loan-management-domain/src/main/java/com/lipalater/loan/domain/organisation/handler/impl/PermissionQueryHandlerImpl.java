package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.PermissionQueryHandler;
import com.lipalater.loan.domain.organisation.model.Permission;
import com.lipalater.loan.domain.organisation.repository.PermissionRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PermissionQueryHandlerImpl implements PermissionQueryHandler {

  private final PermissionRepository permissionRepository;

  @Override
  public List<Permission> findAll() {
    return permissionRepository.findAll();
  }
}
