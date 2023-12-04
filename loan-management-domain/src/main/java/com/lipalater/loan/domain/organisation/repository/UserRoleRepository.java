package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface UserRoleRepository extends BaseRepository<UserRole, Long> {

  List<UserRole> saveRoles(List<UserRole> userRoles);

  void deleteByUserId(Long userId);

  boolean existsByRoleId(Long roleId);
}
