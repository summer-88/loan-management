package com.lipalater.loan.infrastructure.customer.repository;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.dto.customer.enums.IdentifierType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerIdentificationJpaRepository extends
    JpaRepository<CustomerIdentification, Long> {

  CustomerIdentification findByCustomerIdAndIdentifierType(Long customerId,
      IdentifierType identifierType);

  CustomerIdentification findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType,
      String documentKey);
}
