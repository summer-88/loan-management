package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductEntity;
import com.lipalater.loan.infrastructure.loan.mapper.LoanProductMapper;
import com.lipalater.loan.infrastructure.loan.repository.LoanProductJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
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
public class LoanProductRepositoryImpl implements LoanProductRepository {

  private final LoanProductJpaRepository loanProductJpaRepository;

  private final LoanProductMapper loanProductMapper;

  private final PageUtils pageUtils;

  @Override
  public PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry) {
    Page<LoanProductEntity> page = loanProductJpaRepository.findAll(
        getConditionSpecification(loanProductListQry),
        pageUtils.getPageRequest(loanProductListQry));
    return pageUtils.getPageResponse(page, null);
  }

  private Specification<LoanProductEntity> getConditionSpecification(
      LoanProductListQry loanProductListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (StringUtils.hasText(loanProductListQry.getProductName())) {
        predicates.add(cb.equal(root.get("name"), loanProductListQry.getProductName()));
      }

      if (loanProductListQry.getProductGroupId() != null) {
        predicates.add(
            cb.equal(root.get("productGroupId"), loanProductListQry.getProductGroupId()));
      }

      if (StringUtils.hasText(loanProductListQry.getInterestType())) {
        predicates.add(cb.equal(root.get("interestType"),
            InterestType.valueOf(loanProductListQry.getInterestType())));
      }

      if (StringUtils.hasText(loanProductListQry.getAmortizationMethod())) {
        predicates.add(cb.equal(root.get("amortizationMethod"),
            AmortizationType.valueOf(loanProductListQry.getAmortizationMethod())
        ));
      }

      if (StringUtils.hasText(loanProductListQry.getRepaymentFrequencyType())) {
        predicates.add(cb.equal(root.get("repaymentFrequencyType"),
            PeriodFrequencyType.valueOf(loanProductListQry.getRepaymentFrequencyType())
        ));
      }

      if (StringUtils.hasText(loanProductListQry.getInterestRateFrequencyType())) {
        predicates.add(cb.equal(root.get("interestRateFrequencyType"),
            PeriodFrequencyType.valueOf(loanProductListQry.getInterestRateFrequencyType())
        ));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }

  @Override
  public LoanProduct changeStatus(Long id, String status) {
    LoanProductEntity loanProductEntity = loanProductJpaRepository.findById(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, id));
    return null;
  }

  @Override
  public LoanProduct save(LoanProduct loanProduct) {

    return null;
  }

  @Override
  public Optional<LoanProduct> find(Long id) {
    return loanProductJpaRepository.findById(id).map(loanProductMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
