package com.lipalater.loan.infrastracture.organisation.service;

import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.infrastracture.organisation.entity.UserRoleEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.UserRoleMapper;
import com.lipalater.loan.infrastracture.organisation.repository.UserRoleJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class UserRoleRepositoryImpl implements UserRoleRepository {

  private final UserRoleMapper userRoleMapper;

  private final UserRoleJpaRepository userRoleJpaRepository;

  @Override
  public UserRole save(UserRole userRole) {
    UserRoleEntity entity = userRoleMapper.toEntity(userRole);
    entity = userRoleJpaRepository.save(entity);
    return userRoleMapper.toDomain(entity);
  }

  @Override
  public Optional<UserRole> find(Long id) {
    return userRoleJpaRepository.findById(id).map(userRoleMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    userRoleJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public List<UserRole> saveRoles(List<UserRole> userRoles) {
    return userRoleMapper.toDomainList(
        userRoleJpaRepository.saveAll(userRoleMapper.toEntityList(userRoles)));
  }

  @Override
  public void deleteByUserId(Long userId) {
    userRoleJpaRepository.deleteByUserId(userId);
  }

  @Override
  public boolean existsByRoleId(Long roleId) {
    return userRoleJpaRepository.existsByRoleId(roleId);
  }
}
