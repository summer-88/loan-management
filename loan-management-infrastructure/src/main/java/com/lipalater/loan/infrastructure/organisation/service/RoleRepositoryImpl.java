package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.organisation.repository.RoleJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
@Repository
public class RoleRepositoryImpl implements RoleRepository {

  private final RoleJpaRepository roleJpaRepository;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public Role save(Role role) {
    return roleJpaRepository.save(role);
  }

  @Override
  @Transactional
  public Optional<Role> find(Long id) {
    return roleJpaRepository.findById(id);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    roleJpaRepository.deleteById(id);
    return id;
  }

  @Override
  @Transactional
  public Role findByNameIgnoreCase(String name) {
    return roleJpaRepository.findByNameIgnoreCase(name).orElse(null);
  }

  @Override
  @Transactional
  public PageResponse<Role> findAll(RoleListQry roleListQry) {
    Page<Role> page = roleJpaRepository.findAll(getConditionSpecification(roleListQry),
        pageUtils.getPageRequest(roleListQry));
    return pageUtils.getPageResponse(page, page.getContent());
  }

  @Override
  @Transactional
  public List<Role> findList(RoleListQry roleListQry) {
    return roleJpaRepository.findAll(getConditionSpecification(roleListQry));
  }

  private Specification<Role> getConditionSpecification(RoleListQry roleListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (StringUtils.hasText(roleListQry.getRoleName())) {
        predicates.add(cb.equal(root.get("name"), roleListQry.getRoleName()));
      }

      if (StringUtils.hasText(roleListQry.getStatus())) {
        predicates.add(cb.equal(root.get("status"), CommonStatus.valueOf(roleListQry.getStatus())));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
