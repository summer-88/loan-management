package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.accounting.repository.AccountingRuleJpaRepository;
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
public class AccountingRuleRepositoryImpl implements AccountingRuleRepository {

  private final AccountingRuleJpaRepository accountingRuleJpaRepository;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public AccountingRule save(AccountingRule accountingRule) {
    return accountingRuleJpaRepository.save(accountingRule);
  }

  @Override
  @Transactional
  public Optional<AccountingRule> find(Long id) {
    return accountingRuleJpaRepository.findById(id);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    accountingRuleJpaRepository.deleteById(id);

    return id;
  }

  @Override
  @Transactional
  public AccountingRule findByNameIgnoreCase(String name) {
    return accountingRuleJpaRepository.findByNameIgnoreCase(name).orElse(null);
  }

  @Override
  @Transactional
  public List<AccountingRule> findAll() {
    return accountingRuleJpaRepository.findAll();
  }

  @Override
  @Transactional
  public PageResponse<AccountingRule> getPage(PageQuery pageQuery) {
    Page<AccountingRule> page = accountingRuleJpaRepository.findAll(
        getConditionSpecification(),
        pageUtils.getPageRequest(pageQuery));
    return pageUtils.getPageResponse(page, page.getContent());
  }

  private Specification<AccountingRule> getConditionSpecification() {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
