package com.lipalater.loan.domain.customer.repository;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface CustomerIdentificationRepository extends
    BaseRepository<CustomerIdentification, Long> {

  CustomerIdentification findByCustomerIdAndType(Long customerId, IdentifierType identifierType);

  CustomerIdentification findByIdentifierTypeAndDocumentKeyIgnoreCase(IdentifierType identifierType,
      String documentKey);
}
