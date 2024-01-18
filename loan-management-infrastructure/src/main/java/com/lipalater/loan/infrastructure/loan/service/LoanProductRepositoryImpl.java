package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.dto.product.loan.LoanProductListQry;
import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.loan.repository.LoanProductJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
@Repository
public class LoanProductRepositoryImpl implements LoanProductRepository {

  private final LoanProductJpaRepository loanProductJpaRepository;

  private final PageUtils pageUtils;

  @Transactional
  @Override
  public PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry) {
    Page<LoanProduct> page = loanProductJpaRepository.findAll(
        getConditionSpecification(loanProductListQry),
        pageUtils.getPageRequest(loanProductListQry));
    return pageUtils.getPageResponse(page, null);
  }

  @Override
  public Page<LoanProduct> findAll(Pageable pageable) {
    return loanProductJpaRepository.findAll(pageable);
  }

  @Override
  public Optional<LoanProduct> findFirstByName(String name) {
    return loanProductJpaRepository.findFirstByName(name);
  }

  @Override
  public Optional<LoanProduct> findFirstByShortName(String shortName) {
    return loanProductJpaRepository.findFirstByShortName(shortName);
  }

  private Specification<LoanProduct> getConditionSpecification(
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
  public LoanProduct save(LoanProduct loanProduct) {
    return loanProductJpaRepository.saveAndFlush(loanProduct);
  }

  @Transactional
  @Override
  public Optional<LoanProduct> find(Long id) {
    return loanProductJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
