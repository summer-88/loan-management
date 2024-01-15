package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.domain.organisation.repository.RolePermissionRepository;
import com.lipalater.loan.infrastructure.organisation.repository.RolePermissionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class RolePermissionRepositoryImpl implements RolePermissionRepository {

  private final RolePermissionJpaRepository rolePermissionJpaRepository;

  @Override
  public List<RolePermission> saveAll(List<RolePermission> rolePermissions) {
    return rolePermissionJpaRepository.saveAll(rolePermissions);
  }

  @Override
  public void deleteByRoleId(Long roleId) {
    rolePermissionJpaRepository.deleteByRoleId(roleId);
  }

  @Override
  public RolePermission save(RolePermission rolePermission) {
    return rolePermissionJpaRepository.save(rolePermission);
  }

  @Override
  public Optional<RolePermission> find(Long id) {
    return rolePermissionJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    rolePermissionJpaRepository.deleteById(id);
    return id;
  }
}
