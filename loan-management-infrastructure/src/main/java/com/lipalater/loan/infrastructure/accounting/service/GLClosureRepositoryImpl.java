package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.accounting.repository.GLClosureJpaRepository;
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

@RequiredArgsConstructor
@Repository
public class GLClosureRepositoryImpl implements GLClosureRepository {

  private final GLClosureJpaRepository glClosureJpaRepository;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public GLClosure save(GLClosure glClosure) {
    return glClosureJpaRepository.save(glClosure);
  }

  @Override
  @Transactional
  public Optional<GLClosure> find(Long id) {
    return glClosureJpaRepository.findById(id);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    glClosureJpaRepository.deleteById(id);

    return id;
  }

  @Override
  @Transactional
  public GLClosure findFirstByOfficeIdOrderByClosingDateDesc(Long officeId) {
    return glClosureJpaRepository.findFirstByOffice_IdOrderByClosingDateDesc(officeId).orElse(null);
  }

  @Override
  @Transactional
  public List<GLClosure> findAll(GLClosureListQry glClosureListQry) {
    return glClosureJpaRepository.findAll(getConditionSpecification(glClosureListQry));
  }

  @Override
  @Transactional
  public PageResponse<GLClosure> getPage(GLClosureListQry glClosureListQry) {
    Page<GLClosure> page = glClosureJpaRepository.findAll(
        getConditionSpecification(glClosureListQry),
        pageUtils.getPageRequest(glClosureListQry));
    return pageUtils.getPageResponse(page, page.getContent());
  }

  private Specification<GLClosure> getConditionSpecification(
      GLClosureListQry glClosureListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (glClosureListQry.getOfficeId() != null) {
        predicates.add(cb.equal(root.get("office").get("id"),
            glClosureListQry.getOfficeId()));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
