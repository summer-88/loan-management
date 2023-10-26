package com.lipalater.loan.infrastracture.loan;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.domain.loan.repository.LoanRepository;
import com.lipalater.loan.dto.LoanListByStatusQry;
import com.lipalater.loan.dto.LoanListQry;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.loan.entity.LoanEntity;
import com.lipalater.loan.infrastracture.loan.mapper.LoanMapper;
import com.lipalater.loan.infrastracture.loan.repository.LoanJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Repository
public class LoanRepositoryImpl implements LoanRepository {

    private final LoanJpaRepository loanJpaRepository;

    private final LoanMapper loanMapper;

    private final PageUtils pageUtils;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Loan save(Loan loan) {
        LoanEntity loanEntity = loanMapper.toEntity(loan);
        loanEntity = loanJpaRepository.save(loanEntity);
        return loanMapper.toDomain(loanEntity);
    }

    @Override
    public Loan find(Integer id) {
        return loanJpaRepository.findById(id).map(loanMapper::toDomain)
                .orElseThrow(() -> ExceptionFactory.notFound("Loan", id));
    }

    @Override
    public Integer delete(Integer id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public PageResponse<Loan> findByStatus(LoanListByStatusQry loanListByStatusQry, PageQuery pageQuery) {
        Page<LoanEntity> page = loanJpaRepository.findAll(getStatusConditionSpecification(loanListByStatusQry), pageUtils.getPageRequest(pageQuery));
        return pageUtils.getPageResponse(page, loanMapper.toDomainList(page.getContent()));
    }

    @Override
    public PageResponse<Loan> findAll(LoanListQry loanListQry, PageQuery pageQuery) {
        Page<LoanEntity> page = loanJpaRepository.findAll(getConditionSpecification(loanListQry), pageUtils.getPageRequest(pageQuery));
        return pageUtils.getPageResponse(page, loanMapper.toDomainList(page.getContent()));
    }

    private Specification<LoanEntity> getStatusConditionSpecification(LoanListByStatusQry loanListByStatusQry) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(loanListByStatusQry.getLoanOfficerId() != null){
                predicates.add(cb.equal(root.get("loanOfficerId"), loanListByStatusQry.getLoanOfficerId()));
            }
            if(loanListByStatusQry.getOfficeId() != null){
                predicates.add(cb.equal(root.get("officeId") , loanListByStatusQry.getOfficeId()));
            }
            if(StrUtil.isNotBlank(loanListByStatusQry.getStateName())){
                predicates.add(cb.equal(root.get("status") , loanListByStatusQry.getStateName()));
            }
            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
    }

    private Specification<LoanEntity> getConditionSpecification(LoanListQry loanListQry) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(loanListQry.getOfficeId() != null){
                predicates.add(cb.equal(root.get("officeId") , loanListQry.getOfficeId()));
            }
            if(StrUtil.isNotBlank(loanListQry.getExternalId())){
                predicates.add(cb.equal(root.get("externalId") , loanListQry.getExternalId()));
            }
            if(loanListQry.getGroupId() != null){
                predicates.add(cb.equal(root.get("groupId") , loanListQry.getGroupId()));
            }
            if(StrUtil.isNotBlank(loanListQry.getAccountNo())){
                predicates.add(cb.equal(root.get("accountNo") , loanListQry.getAccountNo()));
            }
            if (loanListQry.getDisbursementFromDate() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("disbursementDate"), DateUtil.parseDate(loanListQry.getDisbursementFromDate())));
            }
            if (loanListQry.getDisbursementToDate() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("disbursementDate"), DateUtil.parseDate(loanListQry.getDisbursementToDate())));
            }
            if (loanListQry.getModifiedSinceTimestamp() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("updatedAt"), new Timestamp(loanListQry.getModifiedSinceTimestamp())));
            }

            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
    }
}
