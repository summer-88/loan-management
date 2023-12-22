package com.lipalater.loan.infrastructure.customer.repository;

import com.lipalater.loan.dto.customer.enums.IdentifierType;
import com.lipalater.loan.infrastructure.customer.entity.CustomerBlacklistEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomerBlacklistJpaRepository extends
    JpaRepository<CustomerBlacklistEntity, Long>,
    JpaSpecificationExecutor<CustomerBlacklistEntity> {

  CustomerBlacklistEntity findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType, String documentKey);
}
