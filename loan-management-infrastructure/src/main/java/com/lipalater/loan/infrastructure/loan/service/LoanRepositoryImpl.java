package com.lipalater.loan.infrastructure.loan.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.dto.loan.account.LoanQry;
import com.lipalater.loan.dto.loan.product.LoanListByStatusQry;
import com.lipalater.loan.dto.loan.product.LoanListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.common.mapper.CycleAvoidingMappingContext;
import com.lipalater.loan.infrastructure.loan.entity.LoanEntity;
import com.lipalater.loan.infrastructure.loan.mapper.LoanMapper;
import com.lipalater.loan.infrastructure.loan.repository.LoanJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import java.sql.Timestamp;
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
public class LoanRepositoryImpl implements LoanRepository {

  private final LoanJpaRepository loanJpaRepository;


  private final PageUtils pageUtils;

  private final LoanMapper loanMapper;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public Loan save(Loan loan) {
    CycleAvoidingMappingContext cycleAvoidingMappingContext = new CycleAvoidingMappingContext();
    loanMapper.updateDomain(
        loanJpaRepository.save(loanMapper.toEntity(loan, cycleAvoidingMappingContext)), loan,
        cycleAvoidingMappingContext);
    return loan;
  }

  @Override
  public Optional<Loan> find(Long id) {
    return loanJpaRepository.findById(id).map(loanMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public PageResponse<Loan> findByStatus(LoanListByStatusQry loanListByStatusQry) {
    Page<LoanEntity> page = loanJpaRepository.findAll(
        getStatusConditionSpecification(loanListByStatusQry),
        pageUtils.getPageRequest(loanListByStatusQry));
    return pageUtils.getPageResponse(page, null);
  }

  @Override
  public PageResponse<Loan> findAll(LoanListQry loanListQry) {
    Page<LoanEntity> page = loanJpaRepository.findAll(getConditionSpecification(loanListQry),
        pageUtils.getPageRequest(loanListQry));
    return pageUtils.getPageResponse(page, null);
  }

  @Override
  public Optional<Loan> findByExternalId(String externalId) {
    return Optional.empty();
  }

  @Override
  public PageResponse<Loan> findPage(LoanQry loanQry) {
    Page<LoanEntity> page = loanJpaRepository.findAll(getConditionSpecification(loanQry),
        pageUtils.getPageRequest(loanQry));
    return pageUtils.getPageResponse(page, loanMapper.toDomainList(page.getContent()));
  }

  private Specification<LoanEntity> getStatusConditionSpecification(
      LoanListByStatusQry loanListByStatusQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();
      if (loanListByStatusQry.getLoanOfficerId() != null) {
        predicates.add(cb.equal(root.get("loanOfficerId"), loanListByStatusQry.getLoanOfficerId()));
      }
      if (loanListByStatusQry.getOfficeId() != null) {
        predicates.add(cb.equal(root.get("officeId"), loanListByStatusQry.getOfficeId()));
      }
      if (StringUtils.hasText(loanListByStatusQry.getStateName())) {
        predicates.add(cb.equal(root.get("status"), loanListByStatusQry.getStateName()));
      }
      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }

  private Specification<LoanEntity> getConditionSpecification(LoanListQry loanListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (loanListQry.getOfficeId() != null) {
        predicates.add(cb.equal(root.get("officeId"), loanListQry.getOfficeId()));
      }
      if (StringUtils.hasText(loanListQry.getExternalId())) {
        predicates.add(cb.equal(root.get("externalId"), loanListQry.getExternalId()));
      }
      if (loanListQry.getGroupId() != null) {
        predicates.add(cb.equal(root.get("groupId"), loanListQry.getGroupId()));
      }
      if (StringUtils.hasText(loanListQry.getAccountNo())) {
        predicates.add(cb.equal(root.get("accountNumber"), loanListQry.getAccountNo()));
      }
      if (loanListQry.getDisbursementFromDate() != null) {
        predicates.add(cb.greaterThanOrEqualTo(root.get("disbursementDate"),
            DateUtil.parseDate(loanListQry.getDisbursementFromDate())));
      }
      if (loanListQry.getDisbursementToDate() != null) {
        predicates.add(cb.lessThanOrEqualTo(root.get("disbursementDate"),
            DateUtil.parseDate(loanListQry.getDisbursementToDate())));
      }
      if (loanListQry.getModifiedSinceTimestamp() != null) {
        predicates.add(cb.lessThanOrEqualTo(root.get("updatedAt"),
            new Timestamp(loanListQry.getModifiedSinceTimestamp())));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }

  private Specification<LoanEntity> getConditionSpecification(LoanQry loanQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (CharSequenceUtil.isNotBlank(loanQry.getAccountNumber())) {
        predicates.add(cb.equal(root.get("accountNumber"), loanQry.getAccountNumber()));
      }

      if (loanQry.getLoanStatus() != null) {
        predicates.add(cb.equal(root.get("loanStatus"), loanQry.getLoanStatus()));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
