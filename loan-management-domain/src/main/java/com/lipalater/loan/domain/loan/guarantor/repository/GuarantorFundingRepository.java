package com.lipalater.loan.domain.loan.guarantor.repository;

import com.lipalater.loan.domain.loan.guarantor.entity.GuarantorFundingDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GuarantorFundingRepository
    extends JpaRepository<GuarantorFundingDetails, Long>,
    JpaSpecificationExecutor<GuarantorFundingDetails> {

}
