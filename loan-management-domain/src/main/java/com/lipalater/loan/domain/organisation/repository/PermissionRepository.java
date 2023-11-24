package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Permission;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface PermissionRepository extends BaseRepository<Permission, Integer> {

  List<Permission> findAll();
}
