package com.lipalater.loan.infrastructure.customer.repository;

import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.dto.customer.enums.IdentifierType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomerBlacklistJpaRepository extends
    JpaRepository<CustomerBlacklist, Long>,
    JpaSpecificationExecutor<CustomerBlacklist> {

  CustomerBlacklist findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType, String documentKey);
}
