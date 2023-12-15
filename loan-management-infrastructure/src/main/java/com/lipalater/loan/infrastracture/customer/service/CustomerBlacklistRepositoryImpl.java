package com.lipalater.loan.infrastracture.customer.service;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.customer.entity.CustomerBlacklistEntity;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerBlacklistMapper;
import com.lipalater.loan.infrastracture.customer.repository.CustomerBlacklistJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class CustomerBlacklistRepositoryImpl implements CustomerBlacklistRepository {

  private final CustomerBlacklistJpaRepository customerBlacklistJpaRepository;

  private final CustomerBlacklistMapper customerBlacklistMapper;

  private final PageUtils pageUtils;

  @Override
  public CustomerBlacklist save(CustomerBlacklist customerBlacklist) {
    CustomerBlacklistEntity entity = customerBlacklistMapper.toEntity(customerBlacklist);
    entity = customerBlacklistJpaRepository.save(entity);
    return customerBlacklistMapper.toDomain(entity);
  }

  @Override
  public Optional<CustomerBlacklist> find(Long id) {
    return customerBlacklistJpaRepository.findById(id).map(customerBlacklistMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    customerBlacklistJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public CustomerBlacklist findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType, String documentKey) {
    return customerBlacklistMapper.toDomain(
        customerBlacklistJpaRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(identifierType,
            documentKey));
  }

  @Override
  public PageResponse<CustomerBlacklist> findAll(PageQuery pageQuery) {
    Page<CustomerBlacklistEntity> page = customerBlacklistJpaRepository.findAll(
        getConditionSpecification(),
        pageUtils.getPageRequest(pageQuery));
    return pageUtils.getPageResponse(page, customerBlacklistMapper.toDomainList(page.getContent()));
  }

  private Specification<CustomerBlacklistEntity> getConditionSpecification() {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
