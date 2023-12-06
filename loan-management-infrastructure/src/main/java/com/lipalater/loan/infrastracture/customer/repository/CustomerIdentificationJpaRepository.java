package com.lipalater.loan.infrastracture.customer.repository;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.infrastracture.customer.entity.CustomerIdentificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerIdentificationJpaRepository extends
    JpaRepository<CustomerIdentificationEntity, Long> {

  CustomerIdentificationEntity findByCustomerIdAndIdentifierType(Long customerId,
      IdentifierType identifierType);

  CustomerIdentificationEntity findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType,
      String documentKey);
}
