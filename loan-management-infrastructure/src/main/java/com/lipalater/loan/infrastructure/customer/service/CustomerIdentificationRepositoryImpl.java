package com.lipalater.loan.infrastructure.customer.service;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.dto.customer.enums.IdentifierType;
import com.lipalater.loan.infrastructure.customer.repository.CustomerIdentificationJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class CustomerIdentificationRepositoryImpl implements CustomerIdentificationRepository {

  private final CustomerIdentificationJpaRepository customerIdentificationJpaRepository;

  @Override
  public CustomerIdentification save(CustomerIdentification customerIdentification) {
    return customerIdentificationJpaRepository.save(customerIdentification);
  }

  @Override
  public Optional<CustomerIdentification> find(Long id) {
    return customerIdentificationJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    customerIdentificationJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public CustomerIdentification findByCustomerIdAndType(Long customerId,
      IdentifierType identifierType) {
    return customerIdentificationJpaRepository.findByCustomerIdAndIdentifierType(customerId,
            identifierType);
  }

  @Override
  public CustomerIdentification findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType,
      String documentKey) {
    return customerIdentificationJpaRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            identifierType,
            documentKey);
  }
}
