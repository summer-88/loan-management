package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.organisation.model.Permission;
import com.lipalater.loan.domain.organisation.repository.PermissionRepository;
import com.lipalater.loan.infrastracture.organisation.mapper.PermissionMapper;
import com.lipalater.loan.infrastracture.organisation.repository.PermissionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class PermissionRepositoryImpl implements PermissionRepository {

  private final PermissionJpaRepository permissionJpaRepository;

  private final PermissionMapper permissionMapper;

  @Override
  public List<Permission> findAll() {
    return permissionMapper.toDomainList(permissionJpaRepository.findByParentIdIsNull());
  }

  @Override
  public Permission save(Permission permission) {
    throw new BizException("not support");
  }

  @Override
  public Optional<Permission> find(Integer id) {
    return permissionJpaRepository.findById(id).map(permissionMapper::toDomain);
  }

  @Override
  public Integer delete(Integer id) {
    throw new BizException("not support");
  }
}
