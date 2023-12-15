package com.lipalater.loan.infrastracture.customer.service;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.infrastracture.customer.entity.CustomerIdentificationEntity;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerIdentificationMapper;
import com.lipalater.loan.infrastracture.customer.repository.CustomerIdentificationJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class CustomerIdentificationRepositoryImpl implements CustomerIdentificationRepository {

  private final CustomerIdentificationMapper customerIdentificationMapper;

  private final CustomerIdentificationJpaRepository customerIdentificationJpaRepository;

  @Override
  public CustomerIdentification save(CustomerIdentification customerIdentification) {
    CustomerIdentificationEntity entity = customerIdentificationMapper.toEntity(
        customerIdentification);
    entity = customerIdentificationJpaRepository.save(entity);
    return customerIdentificationMapper.toDomain(entity);
  }

  @Override
  public Optional<CustomerIdentification> find(Long id) {
    return customerIdentificationJpaRepository.findById(id)
        .map(customerIdentificationMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    customerIdentificationJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public CustomerIdentification findByCustomerIdAndType(Long customerId,
      IdentifierType identifierType) {
    return customerIdentificationMapper.toDomain(
        customerIdentificationJpaRepository.findByCustomerIdAndIdentifierType(customerId,
            identifierType));
  }

  @Override
  public CustomerIdentification findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType,
      String documentKey) {
    return customerIdentificationMapper.toDomain(
        customerIdentificationJpaRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            identifierType,
            documentKey));
  }
}
