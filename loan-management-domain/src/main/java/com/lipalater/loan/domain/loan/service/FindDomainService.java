package com.lipalater.loan.domain.loan.service;

import static org.springframework.util.CollectionUtils.isEmpty;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanChargeProductRepository;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.domain.loan.repository.FloatingRateRepository;
import com.lipalater.loan.domain.loan.repository.FundRepository;
import com.lipalater.loan.domain.loan.repository.RateRepository;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.repository.StaffRepository;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.EntityName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindDomainService {

  private final FundRepository fundRepository;

  private final LoanChargeProductRepository loanChargeProductRepository;

  private final LoanProductRepository loanProductRepository;

  private final CustomerRepository customerRepository;

  private final RateRepository rateRepository;

  private final FloatingRateRepository floatingRateRepository;

  private final CodeValueRepository codeValueRepository;

  private final StaffRepository staffRepository;

  public LoanProduct findLoanProductByIdIfProvided(final Long loanProductId) {
    LoanProduct loanProduct = null;
    if (loanProductId != null) {
      loanProduct = this.loanProductRepository.find(loanProductId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, loanProductId));
    }
    return loanProduct;
  }

  public Customer findCustomerByIdIfProvided(final Long customerId) {
    Customer customer = null;
    if (customerId != null) {
      customer = this.customerRepository.find(customerId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CUSTOMER, customerId));
    }
    return customer;
  }

  public CodeValue findCodeValueByIdIfProvided(final Long codeValueId) {
    CodeValue codeValue = null;
    if (codeValueId != null) {
      codeValue = this.codeValueRepository.find(codeValueId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CODE_VALUE, codeValueId));
    }
    return codeValue;
  }

  public FloatingRate findFloatingRateByIdIfProvided(final Long floatingRatesId) {
    FloatingRate floatingRate = null;
    if (floatingRatesId != null) {
      floatingRate = this.floatingRateRepository.find(floatingRatesId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FLOATING_RATE, floatingRatesId));
    }
    return floatingRate;
  }

  public Fund findFundByIdIfProvided(final Long fundId) {
    Fund fund = null;
    if (fundId != null) {
      fund = this.fundRepository.find(fundId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FUND, fundId));
    }
    return fund;
  }

  public Staff findStaffByIdIfProvided(final Long staffId) {
    Staff staff = null;
    if (staffId != null) {
      staff = this.staffRepository.find(staffId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.STAFF, staffId));
    }
    return staff;
  }

  public List<ChargeProduct> assembleListOfProductCharges(List<Long> chargeIds) {
    if (isEmpty(chargeIds)) {
      return Collections.emptyList();
    }
    List<ChargeProduct> chargeProducts = new ArrayList<>(chargeIds.size());
    for (Long chargeId : chargeIds) {
      ChargeProduct chargeProduct = loanChargeProductRepository.find(chargeId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CHARGE_PRODUCT, chargeId));
      chargeProducts.add(chargeProduct);
    }
    return chargeProducts;
  }

  public List<Rate> assembleListOfProductRates(List<Long> rateIds) {
    if (isEmpty(rateIds)) {
      return Collections.emptyList();
    }
    List<Rate> rates = new ArrayList<>(rateIds.size());
    for (Long rateId : rateIds) {
      Rate rate = this.rateRepository.find(rateId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.RATE, rateId));
      rates.add(rate);
    }
    return rates;
  }

}
