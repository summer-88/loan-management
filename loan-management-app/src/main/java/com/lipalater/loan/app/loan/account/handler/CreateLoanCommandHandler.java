package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.domain.CalendarEntityType;
import com.lipalater.loan.domain.calendar.domain.CalendarFrequencyType;
import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.domain.CalendarType;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.exception.MinDaysBetweenDisbursalAndFirstRepaymentViolationException;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.util.BigDecimalUtil;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInMonthType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.CREATE)
public class CreateLoanCommandHandler implements CommandSourceHandler<CreateLoanCommand, Result> {

  private final FindDomainService findDomainService;

  private final AprCalculator aprCalculator;

  private final LoanRepository loanRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateLoanCommand command) {
    PostLoansRequest postLoansRequest = command.getPostLoansRequest();
    LoanProduct loanProduct = findDomainService.findLoanProductByIdIfProvided(
        postLoansRequest.getProductId());
    Customer customer = findDomainService.findCustomerByIdIfProvided(
        postLoansRequest.getClientId());
    validateLoanProduct(postLoansRequest, loanProduct);
    BigDecimal principal = postLoansRequest.getPrincipal();
    Integer numberOfRepayments = postLoansRequest.getNumberOfRepayments();
    Fund fund = findDomainService.findFundByIdIfProvided(postLoansRequest.getFundId());
    Staff staff = findDomainService.findStaffByIdIfProvided(postLoansRequest.getLoanOfficerId());
    List<Long> chargeIds = postLoansRequest.getCharges();
    List<ChargeProduct> chargeProducts = findDomainService.assembleListOfProductCharges(chargeIds);
    List<LoanCharge> loanCharges = new ArrayList<>(chargeProducts.size());
    for (ChargeProduct chargeProduct : chargeProducts) {
      LoanCharge loanCharge = LoanCharge.createNewWithoutLoan(chargeProduct, principal,
          chargeProduct.getAmount(), chargeProduct.getChargeTimeType(),
          chargeProduct.getChargeCalculationType(), null, chargeProduct.getChargePaymentMode(),
          numberOfRepayments);
      loanCharges.add(loanCharge);
      if (!loanProduct.hasCurrencyCodeOf(loanCharge.currencyCode())) {
        final String errorMessage = "Charge and Loan must have the same currency.";
        throw new BizException(errorMessage);
      }
      if (loanCharge.getChargePaymentMode().isPaymentModeAccountTransfer()) {
        final Long savingsAccountId = postLoansRequest.getLinkAccountId();
        if (savingsAccountId == null) {
          final String errorMessage = "one of the charges requires linked savings account for payment";
          throw new BizException(errorMessage);
        }
      }
    }
    BigDecimal fixedPrincipalPercentagePerInstallment = postLoansRequest
        .getFixedPrincipalPercentagePerInstallment();
    List<Long> rateIds = postLoansRequest.getRates();
    List<Rate> rates = findDomainService.assembleListOfProductRates(rateIds);
    MonetaryCurrency currency = loanProduct.getCurrency();
    Integer loanTermFrequency = postLoansRequest.getLoanTermFrequency();
    PeriodFrequencyType loanTermFrequencyType = postLoansRequest.getLoanTermFrequencyType();
    Integer repaymentEvery = postLoansRequest.getRepaymentEvery();
    PeriodFrequencyType repaymentFrequencyType = postLoansRequest.getRepaymentFrequencyType();
    NthDayType nthDayType = postLoansRequest.getRepaymentFrequencyNthDayType();
    DayOfWeekType dayOfWeekType = postLoansRequest.getRepaymentFrequencyDayOfWeekType();
    AmortizationType amortizationType = postLoansRequest.getAmortizationType();
    InterestType interestType = postLoansRequest.getInterestType();
    InterestCalculationPeriodType interestCalculationPeriodType = postLoansRequest.getInterestCalculationPeriodType();
    boolean isEqualAmortization = false;
    boolean allowPartialPeriodInterestCalculation = loanProduct.getLoanProductRelatedDetail()
        .isAllowPartialPeriodInterestCalculation();
    BigDecimal interestRatePerPeriod = postLoansRequest.getInterestRatePerPeriod();
    final PeriodFrequencyType interestRatePeriodFrequencyType = loanProduct.getInterestPeriodFrequencyType();

    BigDecimal annualNominalInterestRate = BigDecimal.ZERO;
    if (interestRatePerPeriod != null) {
      annualNominalInterestRate = this.aprCalculator.calculateFrom(interestRatePeriodFrequencyType,
          interestRatePerPeriod,
          numberOfRepayments, repaymentEvery, repaymentFrequencyType);
    }
    Money principalMoney = Money.of(currency, principal);
    LocalDate expectedDisbursementDate = postLoansRequest.getExpectedDisbursementDate();
    LocalDate repaymentsStartingFromDate = postLoansRequest.getRepaymentsStartingFromDate();
    LocalDate calculatedRepaymentsStartingFromDate = repaymentsStartingFromDate;
    if (repaymentFrequencyType == PeriodFrequencyType.MONTHS && nthDayType != null
        && !nthDayType.equals(NthDayType.INVALID)) {
      LocalDate calendarStartDate = repaymentsStartingFromDate;
      if (calendarStartDate == null) {
        calendarStartDate = expectedDisbursementDate;
      }
    }
    if (calculatedRepaymentsStartingFromDate == null) {
      calculatedRepaymentsStartingFromDate = deriveFirstRepaymentDate(repaymentEvery,
          expectedDisbursementDate,
          repaymentFrequencyType, loanProduct.getMinimumDaysBetweenDisbursalAndFirstRepayment());
    }
    validateMinimumDaysBetweenDisbursalAndFirstRepayment(expectedDisbursementDate,
        calculatedRepaymentsStartingFromDate,
        loanProduct.getMinimumDaysBetweenDisbursalAndFirstRepayment());
    Integer graceOnPrincipalPayment = postLoansRequest.getGraceOnPrincipalPayment();
    Integer graceOnInterestPayment = postLoansRequest.getGraceOnInterestPayment();
    Integer graceOnInterestCharged = postLoansRequest.getGraceOnInterestCharged();
    Integer graceOnArrearsAgeing = postLoansRequest.getGraceOnArrearsAgeing();
    Integer recurringMoratoriumOnPrincipalPeriods = postLoansRequest.getRecurringMoratoriumOnPrincipalPeriods();
    LocalDate interestChargedFromDate = postLoansRequest.getInterestChargedFromDate();
    BigDecimal inArrearsTolerance = postLoansRequest.getInArrearsTolerance();
    Money inArrearsToleranceMoney = Money.of(currency, inArrearsTolerance);
    BigDecimal fixedEmiAmount = postLoansRequest.getFixedEmiAmount();
    BigDecimal maxOutstandingLoanBalance = postLoansRequest.getMaxOutstandingLoanBalance();
    DaysInMonthType daysInMonthType = loanProduct.fetchDaysInMonthType();
    DaysInYearType daysInYearType = postLoansRequest.getDaysInYearType();
    if (daysInYearType == null) {
      daysInYearType = loanProduct.fetchDaysInYearType();
    }
    final boolean isInterestRecalculationEnabled = loanProduct.isInterestRecalculationEnabled();
    RecalculationFrequencyType recalculationFrequencyType = null;
    CalendarInstance restCalendarInstance = null;
    RecalculationFrequencyType compoundingFrequencyType = null;
    CalendarInstance compoundingCalendarInstance = null;
    InterestRecalculationCompoundingMethod compoundingMethod = null;
    boolean allowCompoundingOnEod = false;








    return null;
  }
  private CalendarInstance createCalendarForSameAsRepayment(final Integer repaymentEvery,
      final PeriodFrequencyType repaymentPeriodFrequencyType, final LocalDate expectedDisbursementDate) {
    final Integer recalculationFrequencyNthDay = null;
    final Integer repeatsOnDay = expectedDisbursementDate.get(ChronoField.DAY_OF_WEEK);
    return createInterestRecalculationCalendarInstance(expectedDisbursementDate, repaymentEvery,
        CalendarFrequencyType.from(repaymentPeriodFrequencyType), recalculationFrequencyNthDay, repeatsOnDay);
  }
  private CalendarInstance createInterestRecalculationCalendarInstance(final LocalDate calendarStartDate, final Integer frequency,
      CalendarFrequencyType calendarFrequencyType, final Integer recalculationFrequencyNthDay, final Integer repeatsOnDay) {
    final String title = "loan_recalculation_detail";
    final Calendar calendar = Calendar.createRepeatingCalendar(title, calendarStartDate, CalendarType.COLLECTION.getValue(),
        calendarFrequencyType, frequency, repeatsOnDay, recalculationFrequencyNthDay);
    return CalendarInstance.from(calendar, null, CalendarEntityType.LOAN_RECALCULATION_REST_DETAIL.getValue());
  }

  private LocalDate deriveFirstRepaymentDate(final Integer repaymentEvery,
      final LocalDate expectedDisbursementDate,
      final PeriodFrequencyType repaymentPeriodFrequencyType,
      final Integer minimumDaysBetweenDisbursalAndFirstRepayment) {

    LocalDate derivedFirstRepayment = null;

    final LocalDate dateBasedOnMinimumDaysBetweenDisbursalAndFirstRepayment = expectedDisbursementDate
        .plusDays(minimumDaysBetweenDisbursalAndFirstRepayment);

    LocalDate dateBasedOnRepaymentFrequency;
    // Derive the first repayment date as greater date among
    // (disbursement date + plus frequency) or
    // (disbursement date + minimum between disbursal and first
    // repayment )
    if (repaymentPeriodFrequencyType.isDaily()) {
      dateBasedOnRepaymentFrequency = expectedDisbursementDate.plusDays(repaymentEvery);
    } else if (repaymentPeriodFrequencyType.isWeekly()) {
      dateBasedOnRepaymentFrequency = expectedDisbursementDate.plusWeeks(repaymentEvery);
    } else if (repaymentPeriodFrequencyType.isMonthly()) {
      dateBasedOnRepaymentFrequency = expectedDisbursementDate.plusMonths(repaymentEvery);
    } /** yearly loan **/
    else {
      dateBasedOnRepaymentFrequency = expectedDisbursementDate.plusYears(repaymentEvery);
    }
    derivedFirstRepayment = dateBasedOnRepaymentFrequency.isAfter(
        dateBasedOnMinimumDaysBetweenDisbursalAndFirstRepayment)
        ? dateBasedOnRepaymentFrequency
        : dateBasedOnMinimumDaysBetweenDisbursalAndFirstRepayment;

    return derivedFirstRepayment;
  }

  private void validateMinimumDaysBetweenDisbursalAndFirstRepayment(final LocalDate disbursalDate,
      final LocalDate firstRepaymentDate,
      final Integer minimumDaysBetweenDisbursalAndFirstRepayment) {

    final LocalDate minimumFirstRepaymentDate = disbursalDate.plusDays(
        minimumDaysBetweenDisbursalAndFirstRepayment);
    if (firstRepaymentDate.isBefore(minimumFirstRepaymentDate)) {
      throw new MinDaysBetweenDisbursalAndFirstRepaymentViolationException(disbursalDate,
          firstRepaymentDate,
          minimumDaysBetweenDisbursalAndFirstRepayment);
    }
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
