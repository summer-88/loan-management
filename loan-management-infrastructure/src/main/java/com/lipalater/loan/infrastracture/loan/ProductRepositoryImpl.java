package com.lipalater.loan.infrastracture.loan;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.enums.AmortizationType;
import com.lipalater.loan.domain.loan.enums.FrequencyType;
import com.lipalater.loan.domain.loan.enums.InterestType;
import com.lipalater.loan.domain.loan.enums.ProductStatus;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.loan.entity.ProductEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ProductMapper;
import com.lipalater.loan.infrastracture.loan.repository.ProductJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJpaRepository productJpaRepository;

    private final ProductMapper productMapper;

    private final PageUtils pageUtils;

    @Override
    public PageResponse<Product> findAll(LoanProductListQry loanProductListQry) {
        Page<ProductEntity> page = productJpaRepository.findAll(getConditionSpecification(loanProductListQry), pageUtils.getPageRequest(loanProductListQry));
        return pageUtils.getPageResponse(page, productMapper.toDomainList(page.getContent()));
    }

    private Specification<ProductEntity> getConditionSpecification(LoanProductListQry loanProductListQry) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(loanProductListQry.getProductName())) {
                predicates.add(cb.equal(root.get("name"), loanProductListQry.getProductName()));
            }

            if (loanProductListQry.getProductGroupId() != null) {
                predicates.add(cb.equal(root.get("productGroupId"), loanProductListQry.getProductGroupId()));
            }

            if (StringUtils.hasText(loanProductListQry.getInterestType())) {
                predicates.add(cb.equal(root.get("interestType"), BaseEnum.getEnumFromString(InterestType.class, loanProductListQry.getInterestType())));
            }

            if (StringUtils.hasText(loanProductListQry.getAmorizationMethod())) {
                predicates.add(cb.equal(root.get("amorizationMethod"), BaseEnum.getEnumFromString(AmortizationType.class, loanProductListQry.getAmorizationMethod())));
            }

            if (StringUtils.hasText(loanProductListQry.getRepaymentFrequencyType())) {
                predicates.add(cb.equal(root.get("repaymentFrequencyType"), BaseEnum.getEnumFromString(FrequencyType.class, loanProductListQry.getRepaymentFrequencyType())));
            }

            if (StringUtils.hasText(loanProductListQry.getInterestRateFrequencyType())) {
                predicates.add(cb.equal(root.get("interestRateFrequencyType"), BaseEnum.getEnumFromString(FrequencyType.class, loanProductListQry.getInterestRateFrequencyType())));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    public Product changeStatus(Integer id, String status) {
        ProductEntity productEntity = productJpaRepository.findById(id).orElseThrow(() -> ExceptionFactory.notFound("loan product", id));
        productEntity.setStatus(ProductStatus.valueOf(status.toUpperCase()));
        return productMapper.toDomain(productJpaRepository.save(productEntity));
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        entity = productJpaRepository.save(entity);
        return productMapper.toDomain(entity);
    }

    @Override
    public Optional<Product> find(Integer id) {
        return productJpaRepository.findById(id).map(productMapper::toDomain);
    }

    @Override
    public Integer delete(Integer id) {
        throw new UnsupportedOperationException();
    }
}
