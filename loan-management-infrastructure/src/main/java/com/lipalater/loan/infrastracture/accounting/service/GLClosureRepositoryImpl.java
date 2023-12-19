package com.lipalater.loan.infrastracture.accounting.service;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.infrastracture.accounting.entity.GLClosureEntity;
import com.lipalater.loan.infrastracture.accounting.mapper.GLClosureMapper;
import com.lipalater.loan.infrastracture.accounting.repository.GLClosureJpaRepository;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class GLClosureRepositoryImpl implements GLClosureRepository {

  private final GLClosureJpaRepository glClosureJpaRepository;

  private final GLClosureMapper glClosureMapper;

  @Override
  @Transactional
  public GLClosure save(GLClosure glClosure) {
    GLClosureEntity entity = glClosureMapper.toEntity(glClosure);
    entity = glClosureJpaRepository.save(entity);
    return glClosureMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<GLClosure> find(Long id) {
    return glClosureJpaRepository.findById(id).map(glClosureMapper::toDomain);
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
    return glClosureJpaRepository.findFirstByOfficeIdOrderByClosingDateDesc(officeId)
        .map(glClosureMapper::toDomain).orElse(null);
  }

  @Override
  @Transactional
  public List<GLClosure> findAll(GLClosureListQry glClosureListQry) {
    return glClosureMapper.toDomainList(
        glClosureJpaRepository.findAll(getConditionSpecification(glClosureListQry)));
  }

  private Specification<GLClosureEntity> getConditionSpecification(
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
