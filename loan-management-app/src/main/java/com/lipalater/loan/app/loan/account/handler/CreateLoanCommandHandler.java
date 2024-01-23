package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.assembler.LoanAssembler;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.domain.CalendarEntityType;
import com.lipalater.loan.domain.calendar.domain.CalendarFrequencyType;
import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.domain.CalendarType;
import com.lipalater.loan.domain.calendar.repository.CalendarInstanceRepository;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.exception.LoanApplicationDateException;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.util.BigDecimalUtil;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.product.loan.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.CREATE)
public class CreateLoanCommandHandler implements CommandSourceHandler<CreateLoanCommand, Result> {

  private final FindDomainService findDomainService;

  private final LoanRepository loanRepository;

  private final LoanAssembler loanAssembler;

  private final CalendarInstanceRepository calendarInstanceRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(CreateLoanCommand command) {
    PostLoansRequest postLoansRequest = command.getPostLoansRequest();
    LoanProduct loanProduct = findDomainService.findLoanProductByIdIfProvided(
        postLoansRequest.getProductId());
    Customer customer = findDomainService.findCustomerByIdIfProvided(
        postLoansRequest.getCustomerId());
    validateLoanProduct(postLoansRequest, loanProduct);
    Loan newLoanApplication = loanAssembler.assembleFrom(postLoansRequest, customer, loanProduct);
    validateSubmittedOnDate(newLoanApplication);
    LoanProductRelatedDetail productRelatedDetail = newLoanApplication.repaymentScheduleDetail();
    if (loanProduct.getLoanProductConfigurableAttributes() != null) {
      updateProductRelatedDetails(productRelatedDetail, newLoanApplication);
    }
    newLoanApplication.setTopup(false);
    loanRepository.save(newLoanApplication);
    if (loanProduct.isInterestRecalculationEnabled()) {
      createAndPersistCalendarInstanceForInterestRecalculation(newLoanApplication);
    }

    return SingleResponse.of(Result.builder().resourceId(newLoanApplication.getId()).build());
  }

  private void createAndPersistCalendarInstanceForInterestRecalculation(final Loan loan) {

    LocalDate calendarStartDate = loan.getExpectedDisbursedOnLocalDate();
    Integer repeatsOnDay = null;
    final RecalculationFrequencyType recalculationFrequencyType = loan.loanInterestRecalculationDetails()
        .getRestFrequencyType();
    Integer recalculationFrequencyNthDay = loan.loanInterestRecalculationDetails()
        .getRestFrequencyOnDay();
    if (recalculationFrequencyNthDay == null) {
      recalculationFrequencyNthDay = loan.loanInterestRecalculationDetails()
          .getRestFrequencyNthDay();
      repeatsOnDay = loan.loanInterestRecalculationDetails().getRestFrequencyWeekday();
    }

    Integer frequency = loan.loanInterestRecalculationDetails().getRestInterval();
    CalendarEntityType calendarEntityType = CalendarEntityType.LOAN_RECALCULATION_REST_DETAIL;
    final String title =
        "loan_recalculation_detail_" + loan.loanInterestRecalculationDetails().getId();

    createCalendar(loan, calendarStartDate, recalculationFrequencyNthDay, repeatsOnDay,
        recalculationFrequencyType, frequency,
        calendarEntityType, title);

    if (loan.loanInterestRecalculationDetails().getInterestRecalculationCompoundingMethod()
        .isCompoundingEnabled()) {
      LocalDate compoundingStartDate = loan.getExpectedDisbursedOnLocalDate();
      Integer compoundingRepeatsOnDay = null;
      final RecalculationFrequencyType recalculationCompoundingFrequencyType = loan.loanInterestRecalculationDetails()
          .getCompoundingFrequencyType();
      Integer recalculationCompoundingFrequencyNthDay = loan.loanInterestRecalculationDetails()
          .getCompoundingFrequencyOnDay();
      if (recalculationCompoundingFrequencyNthDay == null) {
        recalculationCompoundingFrequencyNthDay = loan.loanInterestRecalculationDetails()
            .getCompoundingFrequencyNthDay();
        compoundingRepeatsOnDay = loan.loanInterestRecalculationDetails()
            .getCompoundingFrequencyWeekday();
      }

      Integer compoundingFrequency = loan.loanInterestRecalculationDetails()
          .getCompoundingInterval();
      CalendarEntityType compoundingCalendarEntityType = CalendarEntityType.LOAN_RECALCULATION_COMPOUNDING_DETAIL;
      final String compoundingCalendarTitle = "loan_recalculation_detail_compounding_frequency"
          + loan.loanInterestRecalculationDetails().getId();

      createCalendar(loan, compoundingStartDate, recalculationCompoundingFrequencyNthDay,
          compoundingRepeatsOnDay,
          recalculationCompoundingFrequencyType, compoundingFrequency,
          compoundingCalendarEntityType, compoundingCalendarTitle);
    }

  }

  private void createCalendar(final Loan loan, LocalDate calendarStartDate,
      Integer recalculationFrequencyNthDay,
      final Integer repeatsOnDay, final RecalculationFrequencyType recalculationFrequencyType,
      Integer frequency,
      CalendarEntityType calendarEntityType, final String title) {
    CalendarFrequencyType calendarFrequencyType = CalendarFrequencyType.INVALID;
    Integer updatedRepeatsOnDay = repeatsOnDay;
    switch (recalculationFrequencyType) {
      case DAILY:
        calendarFrequencyType = CalendarFrequencyType.DAILY;
        break;
      case MONTHLY:
        calendarFrequencyType = CalendarFrequencyType.MONTHLY;
        break;
      case SAME_AS_REPAYMENT_PERIOD:
        frequency = loan.repaymentScheduleDetail().getRepayEvery();
        calendarFrequencyType = CalendarFrequencyType.from(
            loan.repaymentScheduleDetail().getRepaymentPeriodFrequencyType());
        calendarStartDate = loan.getExpectedDisbursedOnLocalDate();
        if (updatedRepeatsOnDay == null) {
          updatedRepeatsOnDay = calendarStartDate.get(ChronoField.DAY_OF_WEEK);
        }
        break;
      case WEEKLY:
        calendarFrequencyType = CalendarFrequencyType.WEEKLY;
        break;
      default:
        break;
    }

    final Calendar calendar = Calendar.createRepeatingCalendar(title, calendarStartDate,
        CalendarType.COLLECTION.getValue(),
        calendarFrequencyType, frequency, updatedRepeatsOnDay, recalculationFrequencyNthDay);
    final CalendarInstance calendarInstance = CalendarInstance.from(calendar,
        loan.loanInterestRecalculationDetails().getId(),
        calendarEntityType.getValue());
    this.calendarInstanceRepository.save(calendarInstance);
  }

  private void updateProductRelatedDetails(LoanProductRelatedDetail productRelatedDetail,
      Loan loan) {
    final Boolean amortization = loan.loanProduct().getLoanProductConfigurableAttributes()
        .getAmortizationType();
    final Boolean arrearsTolerance = loan.loanProduct().getLoanProductConfigurableAttributes()
        .getInArrearsTolerance();
    final Boolean graceOnArrearsAging = loan.loanProduct().getLoanProductConfigurableAttributes()
        .getGraceOnArrearsAgeing();
    final Boolean interestCalcPeriod = loan.loanProduct().getLoanProductConfigurableAttributes()
        .getInterestCalculationPeriodType();
    final Boolean interestMethod = loan.loanProduct().getLoanProductConfigurableAttributes()
        .getInterestType();
    final Boolean graceOnPrincipalAndInterestPayment = loan.loanProduct()
        .getLoanProductConfigurableAttributes()
        .getGraceOnPrincipalAndInterestPayment();
    final Boolean repaymentEvery = loan.loanProduct().getLoanProductConfigurableAttributes()
        .getRepaymentEvery();
    final Boolean transactionProcessingStrategy = loan.loanProduct()
        .getLoanProductConfigurableAttributes()
        .getTransactionProcessingStrategy();

    if (Boolean.FALSE.equals(amortization)) {
      productRelatedDetail.setAmortizationType(
          loan.loanProduct().getLoanProductRelatedDetail().getAmortizationType());
    }
    if (Boolean.FALSE.equals(arrearsTolerance)) {
      productRelatedDetail.setInArrearsTolerance(
          loan.loanProduct().getLoanProductRelatedDetail().getArrearsTolerance());
    }
    if (Boolean.FALSE.equals(graceOnArrearsAging)) {
      productRelatedDetail.setGraceOnArrearsAgeing(
          loan.loanProduct().getLoanProductRelatedDetail().getGraceOnArrearsAgeing());
    }
    if (Boolean.FALSE.equals(interestCalcPeriod)) {
      productRelatedDetail.setInterestCalculationPeriodType(
          loan.loanProduct().getLoanProductRelatedDetail().getInterestCalculationPeriodType());
    }
    if (Boolean.FALSE.equals(interestMethod)) {
      productRelatedDetail.setInterestType(
          loan.loanProduct().getLoanProductRelatedDetail().getInterestType());
    }
    if (Boolean.FALSE.equals(graceOnPrincipalAndInterestPayment)) {
      productRelatedDetail.setGraceOnInterestPayment(
          loan.loanProduct().getLoanProductRelatedDetail().getGraceOnInterestPayment());
      productRelatedDetail.setGraceOnPrincipalPayment(
          loan.loanProduct().getLoanProductRelatedDetail().getGraceOnPrincipalPayment());
    }
    if (Boolean.FALSE.equals(repaymentEvery)) {
      productRelatedDetail.setRepayEvery(
          loan.loanProduct().getLoanProductRelatedDetail().getRepayEvery());
    }
    if (Boolean.FALSE.equals(transactionProcessingStrategy)) {
      loan.updateTransactionProcessingStrategy(loan.loanProduct().getRepaymentStrategy());
    }
  }

  private void validateSubmittedOnDate(final Loan loan) {
    final LocalDate startDate = loan.loanProduct().getStartDate();
    final LocalDate closeDate = loan.loanProduct().getCloseDate();
    final LocalDate expectedFirstRepaymentOnDate = loan.getExpectedFirstRepaymentOnDate();
    final LocalDate submittedOnDate = loan.getSubmittedOnDate();

    String defaultUserMessage = "";
    if (startDate != null && submittedOnDate.isBefore(startDate)) {
      defaultUserMessage = "submittedOnDate cannot be before the loan product startDate.";
      throw new LoanApplicationDateException(
          "submitted.on.date.cannot.be.before.the.loan.product.start.date", defaultUserMessage,
          submittedOnDate.toString(), startDate.toString());
    }

    if (closeDate != null && submittedOnDate.isAfter(closeDate)) {
      defaultUserMessage = "submittedOnDate cannot be after the loan product closeDate.";
      throw new LoanApplicationDateException(
          "submitted.on.date.cannot.be.after.the.loan.product.close.date", defaultUserMessage,
          submittedOnDate.toString(), closeDate.toString());
    }

    if (expectedFirstRepaymentOnDate != null && submittedOnDate.isAfter(
        expectedFirstRepaymentOnDate)) {
      defaultUserMessage = "submittedOnDate cannot be after the loans  expectedFirstRepaymentOnDate.";
      throw new LoanApplicationDateException(
          "submitted.on.date.cannot.be.after.the.loan.expected.first.repayment.date",
          defaultUserMessage, submittedOnDate.toString(), expectedFirstRepaymentOnDate.toString());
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
