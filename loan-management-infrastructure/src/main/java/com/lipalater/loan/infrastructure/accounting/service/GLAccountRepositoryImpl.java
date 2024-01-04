package com.lipalater.loan.infrastructure.accounting.service;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity;
import com.lipalater.loan.infrastructure.accounting.mapper.GLAccountMapper;
import com.lipalater.loan.infrastructure.accounting.repository.GLAccountJpaRepository;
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
public class GLAccountRepositoryImpl implements GLAccountRepository {

  private final GLAccountJpaRepository glAccountJpaRepository;

  private final GLAccountMapper glAccountMapper;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public GLAccount save(GLAccount glAccount) {
    GLAccountEntity entity = glAccountMapper.toEntity(glAccount);
    entity = glAccountJpaRepository.save(entity);
    return glAccountMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<GLAccount> find(Long id) {
    return glAccountJpaRepository.findById(id).map(glAccountMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    glAccountJpaRepository.deleteById(id);

    return id;
  }

  @Override
  @Transactional
  public List<GLAccount> findByGlCodeOrNameIgnoreCase(String glCode, String name) {
    return glAccountMapper.toDomainList(
        glAccountJpaRepository.findByGlCodeOrNameIgnoreCase(glCode, name));
  }

  @Override
  @Transactional
  public List<GLAccount> findAll(GLAccountListQry glAccountListQry) {
    return glAccountMapper.toDomainList(
        glAccountJpaRepository.findAll(getConditionSpecification(glAccountListQry)));
  }

  @Override
  @Transactional
  public PageResponse<GLAccount> getPage(GLAccountListQry glAccountListQry) {
    Page<GLAccountEntity> page = glAccountJpaRepository.findAll(
        getConditionSpecification(glAccountListQry),
        pageUtils.getPageRequest(glAccountListQry));
    return pageUtils.getPageResponse(page, glAccountMapper.toDomainList(page.getContent()));
  }

  @Override
  @Transactional
  public List<GLAccount> findByTagIdIn(List<Long> tagIdList) {
    return glAccountMapper.toDomainList(glAccountJpaRepository.findByTagIdIn(tagIdList));
  }

  @Override
  @Transactional
  public List<GLAccount> findByDisabledAndUsageAndIdNot(Boolean disabled, GLAccountUsage usage,
      Long id) {
    return glAccountMapper.toDomainList(
        glAccountJpaRepository.findByDisabledAndUsageAndIdNot(disabled, usage, id));
  }

  private Specification<GLAccountEntity> getConditionSpecification(
      GLAccountListQry glAccountListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (CharSequenceUtil.isNotBlank(glAccountListQry.getType())) {
        predicates.add(cb.equal(root.get("type"), glAccountListQry.getType()));
      }

      if (CharSequenceUtil.isNotBlank(glAccountListQry.getUsage())) {
        predicates.add(cb.equal(root.get("usage"), glAccountListQry.getUsage()));
      }

      if (glAccountListQry.getManualEntriesAllowed() != null) {
        predicates.add(cb.equal(root.get("manualEntriesAllowed"),
            glAccountListQry.getManualEntriesAllowed()));
      }

      if (glAccountListQry.getDisabled() != null) {
        predicates.add(cb.equal(root.get("disabled"), glAccountListQry.getDisabled()));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
