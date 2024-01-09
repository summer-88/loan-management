package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.util.BigDecimalUtil;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.CREATE)
public class CreateLoanCommandHandler implements CommandSourceHandler<CreateLoanCommand, Result> {

  private final FindDomainService findDomainService;

  private final LoanRepository loanRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateLoanCommand command) {
    PostLoansRequest postLoansRequest = command.getPostLoansRequest();
    LoanProduct loanProduct = findDomainService.findLoanProductByIdIfProvided(
        postLoansRequest.getProductId());
    Customer customer = findDomainService.findCustomerByIdIfProvided(
        postLoansRequest.getClientId());
    validateLoanProduct(postLoansRequest, loanProduct);

    Fund fund = findDomainService.findFundByIdIfProvided(postLoansRequest.getFundId());
    Staff staff = findDomainService.findStaffByIdIfProvided(postLoansRequest.getLoanOfficerId());

    return null;
  }

  private void validateLoanProduct(PostLoansRequest postLoansRequest, LoanProduct loanProduct) {
    loanRepository.findByExternalId(postLoansRequest.getExternalId())
        .ifPresent(loan -> ExceptionFactory.conflict(EntityName.LOAN, loan.getExternalId()));

    findDomainService.findCodeValueByIdIfProvided(postLoansRequest.getLoanPurposeId());

    if (postLoansRequest.getFixedPrincipalPercentagePerInstallment() != null
        && postLoansRequest.getAmortizationType().isEqualPrincipal()) {
      throw ExceptionFactory.validationFailed(
          "Fixed principal percentage is not allowed for equal principal amortization type");
    }

    BigDecimal principalAmount = postLoansRequest.getPrincipal();
    BigDecimal minPrincipalAmount = loanProduct.getMinPrincipal();
    BigDecimal maxPrincipalAmount = loanProduct.getMaxPrincipal();
    if (BigDecimalUtil.isLessThan(principalAmount, minPrincipalAmount)) {
      throw ExceptionFactory.validationFailed(
          "Principal amount cannot be less than " + minPrincipalAmount);
    }
    if (BigDecimalUtil.isGreaterThan(principalAmount, maxPrincipalAmount)) {
      throw ExceptionFactory.validationFailed(
          "Principal amount cannot be greater than " + maxPrincipalAmount);
    }

    Integer numberOfRepayments = postLoansRequest.getNumberOfRepayments();
    Integer minNumberOfRepayments = loanProduct.getMinNumberOfRepayments();
    Integer maxNumberOfRepayments = loanProduct.getMaxNumberOfRepayments();
    if (numberOfRepayments < minNumberOfRepayments) {
      throw ExceptionFactory.validationFailed(
          "Number of repayments cannot be less than " + minNumberOfRepayments);
    }
    if (numberOfRepayments > maxNumberOfRepayments) {
      throw ExceptionFactory.validationFailed(
          "Number of repayments cannot be greater than " + maxNumberOfRepayments);
    }

    BigDecimal interestRatePerPeriod = postLoansRequest.getInterestRatePerPeriod();
    BigDecimal minInterestRatePerPeriod = loanProduct.getMinNominalInterestRatePerPeriod();
    BigDecimal maxInterestRatePerPeriod = loanProduct.getMaxNominalInterestRatePerPeriod();
    if (BigDecimalUtil.isLessThan(interestRatePerPeriod, minInterestRatePerPeriod)) {
      throw ExceptionFactory.validationFailed(
          "Interest rate per period cannot be less than " + minInterestRatePerPeriod);
    }
    if (BigDecimalUtil.isGreaterThan(interestRatePerPeriod, maxInterestRatePerPeriod)) {
      throw ExceptionFactory.validationFailed(
          "Interest rate per period cannot be greater than " + maxInterestRatePerPeriod);
    }
  }
}
