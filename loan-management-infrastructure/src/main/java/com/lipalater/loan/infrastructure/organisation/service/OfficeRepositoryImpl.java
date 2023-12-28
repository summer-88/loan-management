package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import com.lipalater.loan.infrastructure.organisation.mapper.OfficeMapper;
import com.lipalater.loan.infrastructure.organisation.repository.OfficeJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
@Repository
public class OfficeRepositoryImpl implements OfficeRepository {

  private final OfficeJpaRepository officeJpaRepository;

  private final OfficeMapper officeMapper;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public Office save(Office office) {
    if (office.getParentId() != null) {
      OfficeEntity officeEntity = officeJpaRepository.findById(office.getParentId())
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.OFFICE, office.getParentId()));
      office.setHierarchy(officeEntity.getHierarchy() + 1);
    } else {
      office.setHierarchy(1);
    }
    OfficeEntity entity = officeMapper.toEntity(office);
    entity = officeJpaRepository.save(entity);
    return officeMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<Office> find(Long officeId) {
    return officeJpaRepository.findById(officeId).map(officeMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    officeJpaRepository.deleteById(id);

    return id;
  }

  @Override
  @Transactional
  public Office findByNameIgnoreCase(String name) {
    return officeJpaRepository.findByNameIgnoreCase(name).map(officeMapper::toDomain).orElse(null);
  }

  @Override
  @Transactional
  public PageResponse<Office> findAll(OfficeListQry officeListQry) {
    Page<OfficeEntity> page = officeJpaRepository.findAll(getConditionSpecification(officeListQry),
        pageUtils.getPageRequest(officeListQry));
    return pageUtils.getPageResponse(page, officeMapper.toDomainList(page.getContent()));
  }

  @Override
  @Transactional
  public List<Office> findList() {
    return officeMapper.toDomainList(officeJpaRepository.findAll());
  }

  private Specification<OfficeEntity> getConditionSpecification(OfficeListQry officeListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (officeListQry.getParentId() != null) {
        predicates.add(cb.equal(root.get("parentId"), officeListQry.getParentId()));
      }

      if (StringUtils.hasText(officeListQry.getName())) {
        predicates.add(cb.like(root.get("name"),
            "%" + officeListQry.getName() + "%"));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
