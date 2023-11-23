package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.PermissionQueryHandler;
import com.lipalater.loan.domain.organisation.model.Permission;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PermissionQueryExecutor {

  private final PermissionQueryHandler permissionQueryHandler;

  public List<Permission> findAll() {
    return permissionQueryHandler.findAll();
  }
}
