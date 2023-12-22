package com.lipalater.loan.infrastructure.customer.repository;

import com.lipalater.loan.dto.customer.enums.IdentifierType;
import com.lipalater.loan.infrastructure.customer.entity.CustomerIdentificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerIdentificationJpaRepository extends
    JpaRepository<CustomerIdentificationEntity, Long> {

  CustomerIdentificationEntity findByCustomerIdAndIdentifierType(Long customerId,
      IdentifierType identifierType);

  CustomerIdentificationEntity findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType,
      String documentKey);
}
