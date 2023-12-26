package com.lipalater.loan.infrastructure.customer.service;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.customer.entity.CustomerEntity;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerMapper;
import com.lipalater.loan.infrastructure.customer.repository.CustomerJpaRepository;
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
import org.springframework.util.StringUtils;


@RequiredArgsConstructor
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

  private final CustomerJpaRepository customerJpaRepository;

  private final CustomerMapper customerMapper;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public Customer save(Customer customer) {
    CustomerEntity entity = customerMapper.toEntity(customer);
    entity = customerJpaRepository.save(entity);
    return customerMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<Customer> find(Long id) {
    return customerJpaRepository.findById(id).map(customerMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional
  public Customer findByPhoneNumber(String phoneNumber) {
    return customerJpaRepository.findByPhoneNumber(phoneNumber).map(customerMapper::toDomain)
        .orElse(null);
  }

  @Override
  @Transactional
  public Customer findByEmail(String email) {
    return customerJpaRepository.findByEmail(email).map(customerMapper::toDomain).orElse(null);
  }

  @Override
  @Transactional
  public PageResponse<Customer> findAll(CustomerListQry customerListQry) {
    Page<CustomerEntity> page = customerJpaRepository.findAll(
        getConditionSpecification(customerListQry),
        pageUtils.getPageRequest(customerListQry));
    return pageUtils.getPageResponse(page, customerMapper.toDomainList(page.getContent()));
  }

  private Specification<CustomerEntity> getConditionSpecification(CustomerListQry customerListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (customerListQry.getId() != null) {
        predicates.add(cb.equal(root.get("id"), customerListQry.getId()));
      }

      if (StringUtils.hasText(customerListQry.getDisplayName())) {
        predicates.add(
            cb.like(root.get("displayName"), "%" + customerListQry.getDisplayName() + "%"));
      }

      if (StringUtils.hasText(customerListQry.getPhoneNumber())) {
        predicates.add(cb.equal(root.get("phoneNumber"), customerListQry.getPhoneNumber()));
      }

      if (StringUtils.hasText(customerListQry.getEmail())) {
        predicates.add(cb.equal(root.get("email"), customerListQry.getEmail()));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
