package com.lipalater.loan.infrastracture.accounting.repository;

import com.lipalater.loan.infrastracture.accounting.entity.GeneralLedgerAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeneralLedgerAccountJpaRepository extends
    JpaRepository<GeneralLedgerAccountEntity, Integer> {

}