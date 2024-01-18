package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LoanProductJpaRepository extends JpaRepository<LoanProduct, Long>,
    JpaSpecificationExecutor<LoanProduct> {

  Optional<LoanProduct> findFirstByName(String name);

  Optional<LoanProduct> findFirstByShortName(String shortName);

}
