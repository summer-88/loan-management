package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.domain.organisation.repository.RolePermissionRepository;
import com.lipalater.loan.infrastracture.organisation.entity.RolePermissionEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.RolePermissionMapper;
import com.lipalater.loan.infrastracture.organisation.repository.RolePermissionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class RolePermissionRepositoryImpl implements RolePermissionRepository {

  private final RolePermissionJpaRepository rolePermissionJpaRepository;

  private final RolePermissionMapper rolePermissionMapper;

  @Override
  public List<RolePermission> saveAll(List<RolePermission> rolePermissions) {
    return rolePermissionMapper.toDomainList(
        rolePermissionJpaRepository.saveAll(rolePermissionMapper.toEntityList(rolePermissions)));
  }

  @Override
  public void deleteByRoleId(Integer roleId) {
    rolePermissionJpaRepository.deleteByRoleId(roleId);
  }

  @Override
  public RolePermission save(RolePermission rolePermission) {
    RolePermissionEntity entity = rolePermissionMapper.toEntity(rolePermission);
    entity = rolePermissionJpaRepository.save(entity);
    return rolePermissionMapper.toDomain(entity);
  }

  @Override
  public Optional<RolePermission> find(Integer id) {
    return rolePermissionJpaRepository.findById(id).map(rolePermissionMapper::toDomain);
  }

  @Override
  public Integer delete(Integer id) {
    rolePermissionJpaRepository.deleteById(id);
    return id;
  }
}
