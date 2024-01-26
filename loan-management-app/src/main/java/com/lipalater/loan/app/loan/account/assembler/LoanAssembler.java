package com.lipalater.loan.app.loan.account.assembler;

import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.domain.CalendarEntityType;
import com.lipalater.loan.domain.calendar.domain.CalendarFrequencyType;
import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.domain.CalendarType;
import com.lipalater.loan.domain.calendar.exception.MeetingFrequencyMismatchException;
import com.lipalater.loan.domain.calendar.service.CalendarUtils;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.loan.account.data.DisbursementData;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.data.LoanTermVariationsData;
import com.lipalater.loan.domain.loan.account.exception.ExceedingTrancheCountException;
import com.lipalater.loan.domain.loan.account.exception.LoanApplicationDateException;
import com.lipalater.loan.domain.loan.account.exception.MinDaysBetweenDisbursalAndFirstRepaymentViolationException;
import com.lipalater.loan.domain.loan.account.exception.MultiDisbursementDataNotAllowedException;
import com.lipalater.loan.domain.loan.account.exception.MultiDisbursementDataRequiredException;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanApplicationTerms;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanDisbursementDetails;
import com.lipalater.loan.domain.loan.account.model.LoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleGenerator;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleGeneratorFactory;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleModel;
import com.lipalater.loan.domain.loan.account.model.LoanTrancheDisbursementCharge;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.comp.LoanRepaymentScheduleTransactionProcessorFactory;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.domain.loan.comp.MoneyHelper;
import com.lipalater.loan.domain.loan.exception.LoanChargeCannotBeAddedException;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.domain.loan.product.service.LoanEnumerations;
import com.lipalater.loan.domain.loan.repository.FloatingRateRepository;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.holiday.domain.HolidayStatusType;
import com.lipalater.loan.domain.organisation.holiday.repository.HolidayRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.accounting.enums.AccountType;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.loan.account.PostLoansRequest.PostLoansDisbursementData;
import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.loan.enums.LoanTermVariationType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.product.loan.FloatingRateDTO;
import com.lipalater.loan.dto.product.loan.data.FloatingRatePeriodData;
import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import com.lipalater.loan.dto.product.loan.enums.DaysInMonthType;
import com.lipalater.loan.dto.product.loan.enums.DaysInYearType;
import com.lipalater.loan.dto.product.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.product.loan.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.TransactionProcessingStrategy;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

@Component
@RequiredArgsConstructor
public class LoanAssembler {

  private final FindDomainService findDomainService;

  private final AprCalculator aprCalculator;

  private final LoanSummaryWrapper loanSummaryWrapper;

  private final LoanRepaymentScheduleTransactionProcessorFactory loanRepaymentScheduleTransactionProcessorFactory;

  private final LoanScheduleGeneratorFactory loanScheduleFactory;

  private final ConfigurationDomainService configurationDomainService;

  private final FloatingRateRepository floatingRateRepository;

  private final HolidayRepository holidayRepository;

  public Loan assembleFrom(PostLoansRequest postLoansRequest, Customer customer,
      LoanProduct loanProduct) {
    String accountNo = postLoansRequest.getAccountNo();
    TransactionProcessingStrategy transactionProcessingStrategy = postLoansRequest.getTransactionProcessingStrategy();
    Long loanPurposeId = postLoansRequest.getLoanPurposeId();
    Boolean createStandingInstructionAtDisbursement = postLoansRequest.getCreateStandingInstructionAtDisbursement();
    Fund fund = findDomainService.findFundByIdIfProvided(postLoansRequest.getFundId());
    Staff loanOfficer = findDomainService.findStaffByIdIfProvided(
        postLoansRequest.getLoanOfficerId());
    CodeValue loanPurpose = this.findDomainService.findCodeValueByIdIfProvided(
        loanPurposeId);
    List<LoanDisbursementDetails> disbursementDetails = new ArrayList<>();
    BigDecimal fixedEmiAmount = postLoansRequest.getFixedEmiAmount();
    BigDecimal maxOutstandingLoanBalance = null;
    if (loanProduct.isMultiDisburseLoan()) {
      maxOutstandingLoanBalance = postLoansRequest.getMaxOutstandingLoanBalance();
      disbursementDetails = this.fetchDisbursementDetails(postLoansRequest.getDisbursementData());
      if (loanProduct.isDisallowExpectedDisbursements()) {
        if (!disbursementDetails.isEmpty()) {
          final String errorMessage = "For this loan product, disbursement details are not allowed";
          throw new MultiDisbursementDataNotAllowedException("disbursementData", errorMessage);
        }
      } else {
        if (disbursementDetails.isEmpty()) {
          final String errorMessage = "For this loan product, disbursement details must be provided";
          throw new MultiDisbursementDataRequiredException("disbursementData", errorMessage);
        }
      }
      if (disbursementDetails.size() > loanProduct.maxTrancheCount()) {
        final String errorMessage =
            "Number of tranche shouldn't be greater than " + loanProduct.maxTrancheCount();
        throw new ExceedingTrancheCountException("disbursementData", errorMessage,
            loanProduct.maxTrancheCount(), disbursementDetails.size());
      }
    }
    AccountType loanAccountType = postLoansRequest.getLoanType();
    Set<LoanCharge> loanCharges = this.fetchLoanCharges(postLoansRequest, loanProduct,
        disbursementDetails);
    for (LoanCharge loanCharge : loanCharges) {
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
    Loan loanApplication = null;
    List<Rate> rates = this.findDomainService.assembleListOfProductRates(
        postLoansRequest.getRates());
    LoanApplicationTerms loanApplicationTerms = this.assembleLoanApplicationTermsFrom(
        postLoansRequest, loanProduct);
    LoanProductRelatedDetail loanProductRelatedDetail = loanApplicationTerms.toLoanProductRelatedDetail();
    BigDecimal interestRateDifferential = postLoansRequest.getInterestRateDifferential();
    Boolean isFloatingInterestRate = postLoansRequest.getIsFloatingInterestRate();
    loanApplication = Loan.newIndividualLoanApplication(accountNo, customer, loanAccountType,
        loanProduct, fund,
        loanOfficer, loanPurpose, transactionProcessingStrategy, loanProductRelatedDetail,
        loanCharges,
        fixedEmiAmount, disbursementDetails, maxOutstandingLoanBalance,
        createStandingInstructionAtDisbursement,
        isFloatingInterestRate, interestRateDifferential, rates,
        fixedPrincipalPercentagePerInstallment);
    String externalId = postLoansRequest.getExternalId();
    LocalDate submittedOnDate = postLoansRequest.getSubmittedOnDate();
    if (loanApplication == null) {
      throw new IllegalStateException(
          "No loan application exists for either a client or group (or both).");
    }
    loanApplication.setHelpers(defaultLoanLifecycleStateMachine(), this.loanSummaryWrapper,
        this.loanRepaymentScheduleTransactionProcessorFactory);
    if (loanProduct.isMultiDisburseLoan()) {
      for (final LoanDisbursementDetails loanDisbursementDetails : loanApplication.getDisbursementDetails()) {
        loanDisbursementDetails.updateLoan(loanApplication);
      }
    }
    final boolean isHolidayEnabled = this.configurationDomainService.isRescheduleRepaymentsOnHolidaysEnabled();
    final List<Holiday> holidays = this.holidayRepository.findByOfficeIdAndGreaterThanDate(
        loanApplication.getOfficeId(),
        loanApplicationTerms.getExpectedDisbursementDate(), HolidayStatusType.ACTIVE.getValue());
    final WorkingDays workingDays = this.findDomainService.findWorkingDays();
    final boolean allowTransactionsOnNonWorkingDay = this.configurationDomainService.allowTransactionsOnNonWorkingDayEnabled();
    final boolean allowTransactionsOnHoliday = this.configurationDomainService.allowTransactionsOnHolidayEnabled();
    LoanScheduleModel loanScheduleModel = this.assembleLoanScheduleFrom(loanApplicationTerms,
        new HolidayDetailDTO(isHolidayEnabled, holidays, workingDays), loanCharges);
    loanApplication.loanApplicationSubmittal(loanScheduleModel, loanApplicationTerms,
        defaultLoanLifecycleStateMachine(),
        submittedOnDate, externalId, allowTransactionsOnHoliday, holidays, workingDays,
        allowTransactionsOnNonWorkingDay);
    return loanApplication;
  }

  public HolidayDetailDTO fetchHolidayDetailDTO(Long officeId, LocalDate expectedDisbursementDate) {
    final boolean isHolidayEnabled = this.configurationDomainService.isRescheduleRepaymentsOnHolidaysEnabled();
    final List<Holiday> holidays = this.holidayRepository.findByOfficeIdAndGreaterThanDate(
        officeId, expectedDisbursementDate, HolidayStatusType.ACTIVE.getValue());
    final WorkingDays workingDays = this.findDomainService.findWorkingDays();
    return new HolidayDetailDTO(isHolidayEnabled, holidays, workingDays);
  }

  private LoanLifecycleStateMachine defaultLoanLifecycleStateMachine() {
    final List<LoanStatus> allowedLoanStatuses = Arrays.asList(LoanStatus.values());
    return new DefaultLoanLifecycleStateMachine(allowedLoanStatuses);
  }

  public LoanScheduleModel assembleLoanScheduleFrom(LoanApplicationTerms loanApplicationTerms,
      HolidayDetailDTO detailDTO, Set<LoanCharge> loanCharges) {
    final RoundingMode roundingMode = MoneyHelper.getRoundingMode();
    final MathContext mc = new MathContext(8, roundingMode);
    LoanScheduleGenerator loanScheduleGenerator;
    if (loanApplicationTerms.isEqualAmortization()) {
      if (loanApplicationTerms.getInterestType().isDecliningBalance()) {
        final LoanScheduleGenerator decliningLoanScheduleGenerator = this.loanScheduleFactory
            .create(InterestType.DECLINING_BALANCE);
        LoanScheduleModel loanSchedule = decliningLoanScheduleGenerator.generate(mc,
            loanApplicationTerms, loanCharges, detailDTO);

        loanApplicationTerms
            .updateTotalInterestDue(Money.of(loanApplicationTerms.getCurrency(),
                loanSchedule.getTotalInterestCharged()));

      }
      loanScheduleGenerator = this.loanScheduleFactory.create(InterestType.FLAT);
    } else {
      loanScheduleGenerator = this.loanScheduleFactory.create(
          loanApplicationTerms.getInterestType());
    }

    return loanScheduleGenerator.generate(mc, loanApplicationTerms, loanCharges, detailDTO);
  }

  public LoanApplicationTerms assembleLoanApplicationTermsFrom(PostLoansRequest postLoansRequest,
      LoanProduct loanProduct) {
    MonetaryCurrency monetaryCurrency = loanProduct.getCurrency();
    Currency currency = findDomainService.findCurrencyByCodeIfProvided(monetaryCurrency.getCode());
    Integer loanTermFrequency = postLoansRequest.getLoanTermFrequency();
    PeriodFrequencyType loanTermFrequencyType = postLoansRequest.getLoanTermFrequencyType();
    Integer numberOfRepayments = postLoansRequest.getNumberOfRepayments();
    Integer repaymentEvery = postLoansRequest.getRepaymentEvery();
    PeriodFrequencyType repaymentFrequencyType = postLoansRequest.getRepaymentFrequencyType();
    NthDayType nthDayType = postLoansRequest.getRepaymentFrequencyNthDayType();
    DayOfWeekType dayOfWeekType = postLoansRequest.getRepaymentFrequencyDayOfWeekType();
    AmortizationType amortizationType = postLoansRequest.getAmortizationType();

    boolean isEqualAmortization = false;
    BigDecimal fixedPrincipalPercentagePerInstallment = postLoansRequest
        .getFixedPrincipalPercentagePerInstallment();
    InterestType interestType = postLoansRequest.getInterestType();
    InterestCalculationPeriodType interestCalculationPeriodType = postLoansRequest.getInterestCalculationPeriodType();
    Boolean allowPartialPeriodInterestCalculation = postLoansRequest.getAllowPartialPeriodInterestCalculation();
    if (allowPartialPeriodInterestCalculation == null) {
      allowPartialPeriodInterestCalculation = loanProduct.getLoanProductRelatedDetail()
          .isAllowPartialPeriodInterestCalculation();
    }
    BigDecimal interestRatePerPeriod = postLoansRequest.getInterestRatePerPeriod();
    PeriodFrequencyType interestRatePeriodFrequencyType = loanProduct.getInterestPeriodFrequencyType();

    BigDecimal annualNominalInterestRate = BigDecimal.ZERO;
    if (interestRatePerPeriod != null) {
      annualNominalInterestRate = this.aprCalculator.calculateFrom(interestRatePeriodFrequencyType,
          interestRatePerPeriod, numberOfRepayments, repaymentEvery, repaymentFrequencyType);
    }
    BigDecimal principal = postLoansRequest.getPrincipal();
    Money principalMoney = Money.of(monetaryCurrency, principal);
    LocalDate expectedDisbursementDate = postLoansRequest.getExpectedDisbursementDate();
    LocalDate repaymentsStartingFromDate = postLoansRequest.getRepaymentsStartingFromDate();
    LocalDate calculatedRepaymentsStartingFromDate = repaymentsStartingFromDate;
    Boolean syncDisbursementWithMeeting = postLoansRequest.getSyncDisbursementWithMeeting();
    Long calendarId = postLoansRequest.getCalendarId();
    Calendar calendar = null;
    AccountType loanType = postLoansRequest.getLoanType();
    if ((loanType.isJLGAccount() || loanType.isGroupAccount()) && calendarId != null) {
      calendar = findDomainService.findCalendarByIdIfProvided(calendarId);
      PeriodFrequencyType meetingPeriodFrequency = CalendarUtils.getMeetingPeriodFrequencyType(
          calendar.getRecurrence());
      validateRepaymentFrequencyIsSameAsMeetingFrequency(meetingPeriodFrequency.getValue(),
          repaymentFrequencyType.getValue(),
          CalendarUtils.getInterval(calendar.getRecurrence()), repaymentEvery);
    } else {
      if (repaymentFrequencyType == PeriodFrequencyType.MONTHS && nthDayType != null
          && !nthDayType.equals(NthDayType.INVALID)) {
        LocalDate calendarStartDate = repaymentsStartingFromDate;
        if (calendarStartDate == null) {
          calendarStartDate = expectedDisbursementDate;
        }
        calendar = createLoanCalendar(calendarStartDate, repaymentEvery,
            CalendarFrequencyType.MONTHLY, dayOfWeekType.getValue(), nthDayType.getValue());
      }
    }

    if (calculatedRepaymentsStartingFromDate == null) {
      calculatedRepaymentsStartingFromDate = deriveFirstRepaymentDate(repaymentEvery,
          expectedDisbursementDate, repaymentFrequencyType,
          loanProduct.getMinimumDaysBetweenDisbursalAndFirstRepayment());
    }
    Boolean isSkipMeetingOnFirstDay = false;
    Integer numberOfDays = 0;
    if ((loanType.isJLGAccount() || loanType.isGroupAccount()) && calendar != null) {
      validateRepaymentsStartDateWithMeetingDates(calculatedRepaymentsStartingFromDate, calendar,
          isSkipMeetingOnFirstDay,
          numberOfDays);

      /*
       * If disbursement is synced on meeting, make sure disbursement date is on a meeting date
       */
      if (syncDisbursementWithMeeting != null && syncDisbursementWithMeeting) {
        validateDisbursementDateWithMeetingDates(expectedDisbursementDate, calendar,
            isSkipMeetingOnFirstDay, numberOfDays);
      }
    }
    validateMinimumDaysBetweenDisbursalAndFirstRepayment(expectedDisbursementDate,
        calculatedRepaymentsStartingFromDate,
        loanProduct.getMinimumDaysBetweenDisbursalAndFirstRepayment());
    Integer graceOnPrincipalPayment = postLoansRequest.getGraceOnPrincipalPayment();
    Integer recurringMoratoriumOnPrincipalPeriods = postLoansRequest.getRecurringMoratoriumOnPrincipalPeriods();
    Integer graceOnInterestPayment = postLoansRequest.getGraceOnInterestPayment();
    Integer graceOnInterestCharged = postLoansRequest.getGraceOnInterestCharged();
    LocalDate interestChargedFromDate = postLoansRequest.getInterestChargedFromDate();
    Boolean isInterestChargedFromDateSameAsDisbursalDateEnabled = this.configurationDomainService
        .isInterestChargedFromDateSameAsDisbursementDate();
    Integer graceOnArrearsAgeing = postLoansRequest.getGraceOnArrearsAgeing();
    BigDecimal inArrearsTolerance = postLoansRequest.getInArrearsTolerance();
    Money inArrearsToleranceMoney = Money.of(monetaryCurrency, inArrearsTolerance);
    BigDecimal emiAmount = postLoansRequest.getFixedEmiAmount();
    BigDecimal maxOutstandingBalance = postLoansRequest.getMaxOutstandingLoanBalance();
    List<DisbursementData> disbursementDataList = this.fetchDisbursementData(
        postLoansRequest.getDisbursementData());
    DaysInMonthType daysInMonthType = loanProduct.fetchDaysInMonthType();
    DaysInYearType daysInYearType = postLoansRequest.getDaysInYearType();
    if (daysInYearType == null) {
      daysInYearType = loanProduct.fetchDaysInYearType();
    }
    boolean isInterestRecalculationEnabled = loanProduct.isInterestRecalculationEnabled();
    RecalculationFrequencyType recalculationFrequencyType = null;
    CalendarInstance restCalendarInstance = null;
    RecalculationFrequencyType compoundingFrequencyType = null;
    CalendarInstance compoundingCalendarInstance = null;
    InterestRecalculationCompoundingMethod compoundingMethod = null;
    boolean allowCompoundingOnEod = false;
    if (isInterestRecalculationEnabled) {
      LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails = loanProduct
          .getLoanProductInterestRecalculationDetails();
      recalculationFrequencyType = loanProductInterestRecalculationDetails.getRestFrequencyType();
      Integer repeatsOnDay = null;
      Integer recalculationFrequencyNthDay = loanProductInterestRecalculationDetails.getRestFrequencyOnDay();
      if (recalculationFrequencyNthDay == null) {
        recalculationFrequencyNthDay = loanProductInterestRecalculationDetails.getRestFrequencyNthDay();
        repeatsOnDay = loanProductInterestRecalculationDetails.getRestFrequencyWeekday();
      }
      Integer frequency = loanProductInterestRecalculationDetails.getRestInterval();
      if (recalculationFrequencyType.isSameAsRepayment()) {
        restCalendarInstance = createCalendarForSameAsRepayment(repaymentEvery,
            repaymentFrequencyType,
            expectedDisbursementDate);
      } else {
        LocalDate calendarStartDate = expectedDisbursementDate;
        restCalendarInstance = createInterestRecalculationCalendarInstance(calendarStartDate,
            recalculationFrequencyType, frequency,
            recalculationFrequencyNthDay, repeatsOnDay);
      }
      compoundingMethod = loanProductInterestRecalculationDetails.getInterestRecalculationCompoundingMethod();
      if (compoundingMethod.isCompoundingEnabled()) {
        Integer compoundingRepeatsOnDay = null;
        Integer recalculationCompoundingFrequencyNthDay = loanProductInterestRecalculationDetails.getCompoundingFrequencyOnDay();
        if (recalculationCompoundingFrequencyNthDay == null) {
          recalculationCompoundingFrequencyNthDay = loanProductInterestRecalculationDetails.getCompoundingFrequencyNthDay();
          compoundingRepeatsOnDay = loanProductInterestRecalculationDetails.getCompoundingFrequencyWeekday();
        }
        compoundingFrequencyType = loanProductInterestRecalculationDetails.getCompoundingFrequencyType();
        if (compoundingFrequencyType.isSameAsRepayment()) {
          compoundingCalendarInstance = createCalendarForSameAsRepayment(repaymentEvery,
              repaymentFrequencyType,
              expectedDisbursementDate);
        } else {
          LocalDate calendarStartDate = expectedDisbursementDate;
          compoundingCalendarInstance = createInterestRecalculationCalendarInstance(
              calendarStartDate, compoundingFrequencyType,
              loanProductInterestRecalculationDetails.getCompoundingInterval(),
              recalculationCompoundingFrequencyNthDay,
              compoundingRepeatsOnDay);
        }
        allowCompoundingOnEod = loanProductInterestRecalculationDetails.getAllowCompoundingOnEod();
      }
    }
    final BigDecimal principalThresholdForLastInstalment = loanProduct.getPrincipalThresholdForLastInstallment();

    final Integer installmentAmountInMultiplesOf = loanProduct.getInstallmentAmountInMultiplesOf();

    List<LoanTermVariationsData> loanTermVariations = new ArrayList<>();
    if (loanProduct.isLinkedToFloatingInterestRate()) {
      BigDecimal interestRateDiff = postLoansRequest.getInterestRateDifferential();
      Boolean isFloatingInterestRate = postLoansRequest.getIsFloatingInterestRate();
      List<FloatingRatePeriodData> baseLendingRatePeriods = null;
      floatingRateRepository.retrieveBaseLendingRate();
      FloatingRateDTO floatingRateDTO = new FloatingRateDTO(isFloatingInterestRate,
          expectedDisbursementDate, interestRateDiff,
          baseLendingRatePeriods);
      Collection<FloatingRatePeriodData> applicableRates = loanProduct.fetchInterestRates(
          floatingRateDTO);

      LocalDate interestRateStartDate = DateUtils.getBusinessLocalDate();
      final LocalDate dateValue = null;
      final boolean isSpecificToInstallment = false;
      for (FloatingRatePeriodData periodData : applicableRates) {
        LoanTermVariationsData loanTermVariation = new LoanTermVariationsData(
            LoanEnumerations.loanvariationType(LoanTermVariationType.INTEREST_RATE),
            periodData.getFromDate(),
            periodData.getInterestRate(), dateValue, isSpecificToInstallment);
        if (!interestRateStartDate.isBefore(periodData.getFromDate())) {
          interestRateStartDate = periodData.getFromDate();
          annualNominalInterestRate = periodData.getInterestRate();
        }
        loanTermVariations.add(loanTermVariation);
      }
    }
    Customer customer = findDomainService.findCustomerByIdIfProvided(
        postLoansRequest.getCustomerId());
    Long officeId = customer.getOffice().getId();
    boolean isHolidayEnabled = this.configurationDomainService.isRescheduleRepaymentsOnHolidaysEnabled();
    List<Holiday> holidays = this.holidayRepository.findByOfficeIdAndGreaterThanDate(officeId,
        expectedDisbursementDate,
        HolidayStatusType.ACTIVE.getValue());
    WorkingDays workingDays = findDomainService.findWorkingDays();
    HolidayDetailDTO detailDTO = new HolidayDetailDTO(isHolidayEnabled, holidays, workingDays);
    boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI = this.configurationDomainService
        .isInterestToBeRecoveredFirstWhenGreaterThanEMI();
    boolean isPrincipalCompoundingDisabledForOverdueLoans = this.configurationDomainService
        .isPrincipalCompoundingDisabledForOverdueLoans();
    return LoanApplicationTerms.assembleFrom(currency, loanTermFrequency, loanTermFrequencyType,
        numberOfRepayments, repaymentEvery, repaymentFrequencyType,
        nthDayType == null ? null : nthDayType.getValue(), dayOfWeekType, amortizationType,
        interestType,
        interestRatePerPeriod, interestRatePeriodFrequencyType, annualNominalInterestRate,
        interestCalculationPeriodType, allowPartialPeriodInterestCalculation, principalMoney,
        expectedDisbursementDate,
        repaymentsStartingFromDate, calculatedRepaymentsStartingFromDate, graceOnPrincipalPayment,
        recurringMoratoriumOnPrincipalPeriods, graceOnInterestPayment, graceOnInterestCharged,
        interestChargedFromDate,
        inArrearsToleranceMoney, loanProduct.isMultiDisburseLoan(), emiAmount, disbursementDataList,
        maxOutstandingBalance,
        graceOnArrearsAgeing, daysInMonthType, daysInYearType, isInterestRecalculationEnabled,
        recalculationFrequencyType,
        restCalendarInstance, compoundingMethod, compoundingCalendarInstance,
        compoundingFrequencyType,
        principalThresholdForLastInstalment, installmentAmountInMultiplesOf,
        loanProduct.preCloseInterestCalculationStrategy(), calendar,
        BigDecimal.ZERO, loanTermVariations, isInterestChargedFromDateSameAsDisbursalDateEnabled,
        numberOfDays,
        isSkipMeetingOnFirstDay, detailDTO, allowCompoundingOnEod, isEqualAmortization,
        isInterestToBeRecoveredFirstWhenGreaterThanEMI,
        fixedPrincipalPercentagePerInstallment, isPrincipalCompoundingDisabledForOverdueLoans);
  }

  private CalendarInstance createInterestRecalculationCalendarInstance(
      final LocalDate calendarStartDate,
      final RecalculationFrequencyType recalculationFrequencyType, final Integer frequency,
      final Integer recalculationFrequencyNthDay, final Integer repeatsOnDay) {

    CalendarFrequencyType calendarFrequencyType = CalendarFrequencyType.INVALID;
    switch (recalculationFrequencyType) {
      case DAILY:
        calendarFrequencyType = CalendarFrequencyType.DAILY;
        break;
      case MONTHLY:
        calendarFrequencyType = CalendarFrequencyType.MONTHLY;
        break;
      case WEEKLY:
        calendarFrequencyType = CalendarFrequencyType.WEEKLY;
        break;
      default:
        break;
    }

    return createInterestRecalculationCalendarInstance(calendarStartDate, frequency,
        calendarFrequencyType,
        recalculationFrequencyNthDay, repeatsOnDay);
  }

  private void validateRepaymentsStartDateWithMeetingDates(
      final LocalDate repaymentsStartingFromDate, final Calendar calendar,
      boolean isSkipRepaymentOnFirstDayOfMonth, final Integer numberOfDays) {
    if (repaymentsStartingFromDate != null && !CalendarUtils.isValidRedurringDate(
        calendar.getRecurrence(),
        calendar.getStartDateLocalDate(), repaymentsStartingFromDate,
        isSkipRepaymentOnFirstDayOfMonth, numberOfDays)) {
      final String errorMessage =
          "First repayment date '" + repaymentsStartingFromDate + "' do not fall on a meeting date";
      throw new LoanApplicationDateException("first.repayment.date.do.not.match.meeting.date",
          errorMessage,
          repaymentsStartingFromDate);
    }
  }

  public void validateDisbursementDateWithMeetingDates(final LocalDate expectedDisbursementDate,
      final Calendar calendar,
      Boolean isSkipRepaymentOnFirstMonth, Integer numberOfDays) {
    // disbursement date should fall on a meeting date
    if (calendar != null && !calendar.isValidRecurringDate(expectedDisbursementDate,
        isSkipRepaymentOnFirstMonth, numberOfDays)) {
      final String errorMessage = "Expected disbursement date '" + expectedDisbursementDate
          + "' do not fall on a meeting date";
      throw new LoanApplicationDateException("disbursement.date.do.not.match.meeting.date",
          errorMessage, expectedDisbursementDate);
    }

  }

  private void validateRepaymentFrequencyIsSameAsMeetingFrequency(final Integer meetingFrequency,
      final Integer repaymentFrequency,
      final Integer meetingInterval, final Integer repaymentInterval) {
    // meeting with daily frequency should allow loan products with any
    // frequency.
    if (!PeriodFrequencyType.DAYS.getValue().equals(meetingFrequency)) {
      // repayment frequency must match with meeting frequency
      if (!meetingFrequency.equals(repaymentFrequency)) {
        throw new MeetingFrequencyMismatchException("loanapplication.repayment.frequency",
            "Loan repayment frequency period must match that of meeting frequency period",
            repaymentFrequency);
      } else {
        // repayment frequency is same as meeting frequency repayment
        // interval should be same or multiple of meeting interval
        if (repaymentInterval % meetingInterval != 0) {
          // throw exception: Loan product frequency/interval
          throw new MeetingFrequencyMismatchException("loanapplication.repayment.interval",
              "Loan repayment repaid every # must equal or multiple of meeting interval "
                  + meetingInterval, meetingInterval,
              repaymentInterval);
        }
      }
    }
  }

  private CalendarInstance createCalendarForSameAsRepayment(final Integer repaymentEvery,
      final PeriodFrequencyType repaymentPeriodFrequencyType,
      final LocalDate expectedDisbursementDate) {
    final Integer recalculationFrequencyNthDay = null;
    final Integer repeatsOnDay = expectedDisbursementDate.get(ChronoField.DAY_OF_WEEK);
    return createInterestRecalculationCalendarInstance(
        expectedDisbursementDate, repaymentEvery,
        CalendarFrequencyType.from(repaymentPeriodFrequencyType), recalculationFrequencyNthDay,
        repeatsOnDay);
  }

  private CalendarInstance createInterestRecalculationCalendarInstance(
      final LocalDate calendarStartDate, final Integer frequency,
      CalendarFrequencyType calendarFrequencyType, final Integer recalculationFrequencyNthDay,
      final Integer repeatsOnDay) {
    final String title = "loan_recalculation_detail";
    final Calendar calendar = Calendar.createRepeatingCalendar(title, calendarStartDate,
        CalendarType.COLLECTION.getValue(),
        calendarFrequencyType, frequency, repeatsOnDay, recalculationFrequencyNthDay);
    return CalendarInstance.from(calendar, null,
        CalendarEntityType.LOAN_RECALCULATION_REST_DETAIL.getValue());
  }

  private Calendar createLoanCalendar(final LocalDate calendarStartDate, final Integer frequency,
      CalendarFrequencyType calendarFrequencyType, final Integer repeatsOnDay,
      final Integer repeatsOnNthDayOfMonth) {
    final String title = "loan_schedule";
    final Calendar calendar = Calendar.createRepeatingCalendar(title, calendarStartDate,
        CalendarType.COLLECTION.getValue(),
        calendarFrequencyType, frequency, repeatsOnDay, repeatsOnNthDayOfMonth);
    return calendar;
  }

  public Set<LoanCharge> fetchLoanCharges(PostLoansRequest postLoansRequest,
      LoanProduct loanProduct, List<LoanDisbursementDetails> disbursementDetails) {
    final Set<LoanCharge> loanCharges = new HashSet<>();
    BigDecimal principal = postLoansRequest.getPrincipal();
    Integer numberOfRepayments = postLoansRequest.getNumberOfRepayments();
    boolean isMultiDisbursal = loanProduct.isMultiDisburseLoan();
    LocalDate expectedDisbursementDate = null;
    List<Long> charges = postLoansRequest.getCharges();
    if (!CollectionUtils.isEmpty(charges)) {
      for (Long chargeId : charges) {
        ChargeProduct chargeDefinition = findDomainService.findChargeProductByIdIfProvided(
            chargeId);
        if (chargeDefinition.isOverdueInstallment()) {

          final String defaultUserMessage = "Installment charge cannot be added to the loan.";
          throw new LoanChargeCannotBeAddedException("loanCharge", "overdue.charge",
              defaultUserMessage, null,
              chargeDefinition.getName());
        }
        ChargeTimeType chargeTime = chargeDefinition.getChargeTimeType();
        BigDecimal amount = chargeDefinition.getAmount();
        ChargeCalculationType chargeCalculation = chargeDefinition.getChargeCalculationType();
        LocalDate dueDate = null;
        ChargePaymentMode chargePaymentModeEnum = chargeDefinition.getChargePaymentMode();
        if (!isMultiDisbursal) {
          final LoanCharge loanCharge = LoanCharge.createNewWithoutLoan(chargeDefinition, principal,
              amount, chargeTime,
              chargeCalculation, dueDate, chargePaymentModeEnum, numberOfRepayments);
          loanCharges.add(loanCharge);
        } else {
          List<PostLoansDisbursementData> disbursementData = postLoansRequest.getDisbursementData();
          if (!CollectionUtils.isEmpty(disbursementData)) {
            expectedDisbursementDate = disbursementData.getFirst().getExpectedDisbursementDate();
          }
          if (ChargeTimeType.DISBURSEMENT.equals(chargeDefinition.getChargeTimeType())) {
            for (LoanDisbursementDetails disbursementDetail : disbursementDetails) {
              LoanTrancheDisbursementCharge loanTrancheDisbursementCharge = null;
              if (chargeDefinition.isPercentageOfApprovedAmount()
                  && disbursementDetail.expectedDisbursementDateAsLocalDate()
                  .equals(expectedDisbursementDate)) {
                final LoanCharge loanCharge = LoanCharge.createNewWithoutLoan(chargeDefinition,
                    principal, amount,
                    chargeTime, chargeCalculation, dueDate, chargePaymentModeEnum,
                    numberOfRepayments);
                loanCharges.add(loanCharge);
                if (loanCharge.isTrancheDisbursementCharge()) {
                  loanTrancheDisbursementCharge = new LoanTrancheDisbursementCharge(loanCharge,
                      disbursementDetail);
                  loanCharge.updateLoanTrancheDisbursementCharge(loanTrancheDisbursementCharge);
                }
              } else {
                if (disbursementDetail.expectedDisbursementDateAsLocalDate()
                    .equals(expectedDisbursementDate)) {
                  final LoanCharge loanCharge = LoanCharge.createNewWithoutLoan(chargeDefinition,
                      disbursementDetail.principal(), amount, chargeTime, chargeCalculation,
                      disbursementDetail.expectedDisbursementDateAsLocalDate(),
                      chargePaymentModeEnum,
                      numberOfRepayments);
                  loanCharges.add(loanCharge);
                  if (loanCharge.isTrancheDisbursementCharge()) {
                    loanTrancheDisbursementCharge = new LoanTrancheDisbursementCharge(loanCharge,
                        disbursementDetail);
                    loanCharge.updateLoanTrancheDisbursementCharge(loanTrancheDisbursementCharge);
                  }
                }
              }
            }
          } else if (ChargeTimeType.TRANCHE_DISBURSEMENT.equals(
              chargeDefinition.getChargeTimeType())) {
            LoanTrancheDisbursementCharge loanTrancheDisbursementCharge = null;
            for (LoanDisbursementDetails disbursementDetail : disbursementDetails) {
              if (ChargeTimeType.TRANCHE_DISBURSEMENT.equals(
                  chargeDefinition.getChargeTimeType())) {
                final LoanCharge loanCharge = LoanCharge.createNewWithoutLoan(chargeDefinition,
                    disbursementDetail.principal(), amount, chargeTime, chargeCalculation,
                    disbursementDetail.expectedDisbursementDateAsLocalDate(), chargePaymentModeEnum,
                    numberOfRepayments);
                loanCharges.add(loanCharge);
                loanTrancheDisbursementCharge = new LoanTrancheDisbursementCharge(loanCharge,
                    disbursementDetail);
                loanCharge.updateLoanTrancheDisbursementCharge(loanTrancheDisbursementCharge);
              }
            }
          } else {
            final LoanCharge loanCharge = LoanCharge.createNewWithoutLoan(chargeDefinition,
                principal,
                amount,
                chargeTime, chargeCalculation, dueDate, chargePaymentModeEnum, numberOfRepayments);
            loanCharges.add(loanCharge);
          }
        }
      }
    }
    return loanCharges;
  }

  private List<DisbursementData> fetchDisbursementData(
      List<PostLoansDisbursementData> disbursementData) {
    List<DisbursementData> disbursementDataList = new ArrayList<>();
    if (!CollectionUtils.isEmpty(disbursementData)) {
      for (PostLoansDisbursementData data : disbursementData) {
        LocalDate expectedDisbursementDate = null;
        BigDecimal principal = null;
        BigDecimal netDisbursalAmount = null;

        expectedDisbursementDate = data.getExpectedDisbursementDate();
        principal = data.getPrincipal();
        netDisbursalAmount = data.getNetDisbursalAmount();
        disbursementDataList.add(
            (new DisbursementData(null, expectedDisbursementDate, null, principal,
                netDisbursalAmount,
                null, null, null)));
      }
    }
    return disbursementDataList;
  }

  public List<LoanDisbursementDetails> fetchDisbursementDetails(
      List<PostLoansDisbursementData> disbursementData) {
    List<LoanDisbursementDetails> disbursementDetailsList = new ArrayList<>();
    if (!CollectionUtils.isEmpty(disbursementData)) {
      for (PostLoansDisbursementData data : disbursementData) {
        LocalDate expectedDisbursementDate = null;
        BigDecimal principal = null;
        BigDecimal netDisbursalAmount = null;

        expectedDisbursementDate = data.getExpectedDisbursementDate();
        principal = data.getPrincipal();
        netDisbursalAmount = data.getNetDisbursalAmount();
        disbursementDetailsList.add(
            new LoanDisbursementDetails(expectedDisbursementDate, null, principal,
                netDisbursalAmount));
      }
    }
    return disbursementDetailsList;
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

}
