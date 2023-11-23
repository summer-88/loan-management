package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.Permission;
import java.util.List;

public interface PermissionQueryHandler {

  List<Permission> findAll();
}
