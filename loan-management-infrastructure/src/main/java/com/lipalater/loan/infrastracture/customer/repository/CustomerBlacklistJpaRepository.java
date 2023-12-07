package com.lipalater.loan.infrastracture.customer.repository;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.infrastracture.customer.entity.CustomerBlacklistEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomerBlacklistJpaRepository extends
    JpaRepository<CustomerBlacklistEntity, Long>,
    JpaSpecificationExecutor<CustomerBlacklistEntity> {

  CustomerBlacklistEntity findByIdentifierTypeAndDocumentKeyIgnoreCase(
      IdentifierType identifierType, String documentKey);
}
