package com.lipalater.loan.domain.customer.repository;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.customer.enums.IdentifierType;

public interface CustomerIdentificationRepository extends
    BaseRepository<CustomerIdentification, Long> {

  CustomerIdentification findByCustomerIdAndType(Long customerId, IdentifierType identifierType);

  CustomerIdentification findByIdentifierTypeAndDocumentKeyIgnoreCase(IdentifierType identifierType,
      String documentKey);
}
