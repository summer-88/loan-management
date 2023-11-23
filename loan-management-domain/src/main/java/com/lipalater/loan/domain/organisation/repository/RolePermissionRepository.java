package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface RolePermissionRepository extends BaseRepository<RolePermission, Integer> {

  List<RolePermission> saveAll(List<RolePermission> rolePermissions);

  void deleteByRoleId(Integer roleId);
}
