package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.DisburseLoanCommand;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.domain.accounting.service.AccountTransfersWritePlatformService;
import com.lipalater.loan.domain.accounting.service.JournalEntryWritePlatformService;
import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.domain.CalendarEntityType;
import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.domain.CalendarType;
import com.lipalater.loan.domain.calendar.repository.CalendarInstanceRepository;
import com.lipalater.loan.domain.calendar.repository.CalendarRepository;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.data.ScheduleGeneratorDTO;
import com.lipalater.loan.domain.loan.account.exception.DateMismatchException;
import com.lipalater.loan.domain.loan.account.model.ChangedTransactionDetail;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanDisbursementDetails;
import com.lipalater.loan.domain.loan.account.model.LoanEvent;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleModel;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleModelPeriod;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.account.service.LoanAccountDomainService;
import com.lipalater.loan.domain.loan.account.service.LoanUtilService;
import com.lipalater.loan.domain.loan.comp.LoanRepaymentScheduleTransactionProcessorFactory;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.rescheduleloan.model.LoanRescheduleRequest;
import com.lipalater.loan.domain.loan.schedule.service.LoanScheduleHistoryWriteService;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.transaction.repository.LoanTransactionRepository;
import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.DisburseLoanRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.DISBURSE)
public class DisburseLoanCommandHandler implements
    CommandSourceHandler<DisburseLoanCommand, Result> {

  private final LoanRepository loanRepository;
  private final LoanUtilService loanUtilService;
  private final CalendarInstanceRepository calendarInstanceRepository;
  private final CalendarRepository calendarRepository;
  private final ConfigurationDomainService configurationDomainService;
  private final FindDomainService findDomainService;
  private final PaymentDetailRepository paymentDetailRepository;
  private final LoanScheduleHistoryWriteService loanScheduleHistoryWriteService;
  private final NoteRepository noteRepository;
  private final LoanTransactionRepository loanTransactionRepository;
  private final AccountTransfersWritePlatformService accountTransfersWritePlatformService;
  private final JournalEntryWritePlatformService journalEntryWritePlatformService;
  private final LoanAccountDomainService loanAccountDomainService;
  private final LoanSummaryWrapper loanSummaryWrapper;
  private final LoanRepaymentScheduleTransactionProcessorFactory loanRepaymentScheduleTransactionProcessorFactory;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(DisburseLoanCommand command) {
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    loan.setHelpers(new DefaultLoanLifecycleStateMachine(), this.loanSummaryWrapper,
        this.loanRepaymentScheduleTransactionProcessorFactory);
    DisburseLoanRequest disburseLoanRequest = command.getDisburseLoanRequest();
    if (loan.loanProduct().isDisallowExpectedDisbursements()) {
      // create artificial 'tranche/expected disbursal' as current disburse code expects it for multi-disbursal
      // products
      final LocalDate artificialExpectedDate = loan.getExpectedDisbursedOnLocalDate();
      LoanDisbursementDetails disbursementDetail = new LoanDisbursementDetails(
          artificialExpectedDate, null,
          loan.getDisbursedAmount(), null);
      disbursementDetail.updateLoan(loan);
      loan.getDisbursementDetails().add(disbursementDetail);
    }

    // Get disbursedAmount
    final BigDecimal disbursedAmount = loan.getDisbursedAmount();
    final LocalDate actualDisbursementDate = disburseLoanRequest.getActualDisbursementDate();
    // validate ActualDisbursement Date Against Expected Disbursement Date
    LoanProduct loanProduct = loan.loanProduct();
    if (loanProduct.syncExpectedWithDisbursementDate()) {
      syncExpectedDateWithActualDisbursementDate(loan, actualDisbursementDate);
    }
    this.checkClientOrGroupActive(loan);
    final LocalDate nextPossibleRepaymentDate = loan.getNextPossibleRepaymentDateForRescheduling();
    final LocalDate rescheduledRepaymentDate = disburseLoanRequest.getAdjustRepaymentDate();
    LocalDate recalculateFrom = null;
    if (!loan.isMultiDisburmentLoan()) {
      loan.setActualDisbursementDate(actualDisbursementDate);
    }
    ScheduleGeneratorDTO scheduleGeneratorDTO = loanUtilService.buildScheduleGeneratorDTO(loan,
        recalculateFrom);
    final CalendarInstance calendarInstance = this.calendarInstanceRepository.findByEntityIdAndEntityTypeId(
        loan.getId(), CalendarEntityType.LOANS.getValue());
    PaymentType paymentType = findDomainService.findPaymentTypeByIdIfProvided(
        disburseLoanRequest.getPaymentTypeId());
    PaymentDetail paymentDetail = PaymentDetail.generatePaymentDetail(paymentType,
        disburseLoanRequest.getAccountNumber(), disburseLoanRequest.getCheckNumber(),
        disburseLoanRequest.getRoutingCode(), disburseLoanRequest.getReceiptNumber(),
        disburseLoanRequest.getBankNumber());
    paymentDetail = paymentDetailRepository.save(paymentDetail);
    if (paymentDetail != null && paymentDetail.getPaymentType() != null
        && paymentDetail.getPaymentType().getIsCashPayment()) {
      BigDecimal transactionAmount = disburseLoanRequest.getTransactionAmount();
    }

    final Boolean isPaymnetypeApplicableforDisbursementCharge = configurationDomainService
        .isPaymnetypeApplicableforDisbursementCharge();
    updateLoanCounters(loan, actualDisbursementDate);
    loan.validateAccountStatus(LoanEvent.LOAN_DISBURSED);
    boolean canDisburse = loan.canDisburse(actualDisbursementDate);
    Money amountBeforeAdjust = loan.getPrincipal();
    ChangedTransactionDetail changedTransactionDetail = null;
    final List<Long> existingTransactionIds = new ArrayList<>();
    final List<Long> existingReversedTransactionIds = new ArrayList<>();
    if (canDisburse) {
      BigDecimal netDisbursalAmount = disburseLoanRequest.getNetDisbursalAmount();
      if (netDisbursalAmount != null) {
        loan.setNetDisbursalAmount(netDisbursalAmount);
      }
      Money disburseAmount = loan.adjustDisburseAmount(disburseLoanRequest.getTransactionAmount(),
          actualDisbursementDate);
      Money amountToDisburse = disburseAmount.copy();
      boolean recalculateSchedule = amountBeforeAdjust.isNotEqualTo(loan.getPrincipal());
      final String txnExternalId = disburseLoanRequest.getExternalId();
      existingTransactionIds.addAll(loan.findExistingTransactionIds());
      existingReversedTransactionIds.addAll(loan.findExistingReversedTransactionIds());
      LoanTransaction disbursementTransaction = LoanTransaction.disbursement(loan.getOffice(),
          amountToDisburse, paymentDetail,
          actualDisbursementDate, txnExternalId);
      disbursementTransaction.updateLoan(loan);
      loan.addLoanTransaction(disbursementTransaction);

      if (loan.getRepaymentScheduleInstallments().isEmpty()) {
        /*
         * If no schedule, generate one (applicable to non-tranche multi-disbursal loans)
         */
        recalculateSchedule = true;
      }
      loan.regenerateScheduleOnDisbursement(scheduleGeneratorDTO, recalculateSchedule,
          actualDisbursementDate, disburseLoanRequest.getFixedEmiAmount(),
          nextPossibleRepaymentDate, rescheduledRepaymentDate);
      if (loan.repaymentScheduleDetail().isInterestRecalculationEnabled()) {
        createAndSaveLoanScheduleArchive(loan, scheduleGeneratorDTO);
      }
      CustomUser customUser = SecurityUtils.getCurrentUser();
      User currentUser = null;
      if (customUser != null) {
        currentUser = findDomainService.findUserByIdIfProvided(customUser.getId());
      }
      if (isPaymnetypeApplicableforDisbursementCharge) {
        changedTransactionDetail = loan.disburse(currentUser, actualDisbursementDate,
            scheduleGeneratorDTO, paymentDetail);
      } else {
        changedTransactionDetail = loan.disburse(currentUser, actualDisbursementDate,
            scheduleGeneratorDTO, null);
      }
      loan.adjustNetDisbursalAmount(amountToDisburse.getAmount());
    }
    loan = loanRepository.save(loan);

    final String noteText = disburseLoanRequest.getNote();
    if (StringUtils.isNotBlank(noteText)) {
      final Note note = Note.loanNote(loan, noteText);
      this.noteRepository.save(note);
    }

    if (changedTransactionDetail != null) {
      for (final Map.Entry<Long, LoanTransaction> mapEntry : changedTransactionDetail.getNewTransactionMappings()
          .entrySet()) {
        this.loanTransactionRepository.save(mapEntry.getValue());
        this.accountTransfersWritePlatformService.updateLoanTransaction(mapEntry.getKey(),
            mapEntry.getValue());
      }
    }

    postJournalEntries(loan, existingTransactionIds, existingReversedTransactionIds);

    final Set<LoanCharge> loanCharges = loan.charges();
    final Map<Long, BigDecimal> disBuLoanCharges = new HashMap<>();
    for (final LoanCharge loanCharge : loanCharges) {
      if (loanCharge.isDueAtDisbursement() && loanCharge.getChargePaymentMode()
          .isPaymentModeAccountTransfer()
          && loanCharge.isChargePending()) {
        disBuLoanCharges.put(loanCharge.getId(), loanCharge.amountOutstanding());
      }
    }

    updateRecurringCalendarDatesForInterestRecalculation(loan);
    this.loanAccountDomainService.recalculateAccruals(loan);

    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }

  private void updateRecurringCalendarDatesForInterestRecalculation(final Loan loan) {

    if (loan.repaymentScheduleDetail().isInterestRecalculationEnabled()
        && loan.loanInterestRecalculationDetails().getRestFrequencyType().isSameAsRepayment()) {
      final CalendarInstance calendarInstanceForInterestRecalculation = this.calendarInstanceRepository
          .findByEntityIdAndEntityTypeIdAndCalendarTypeId(loan.loanInterestRecalculationDetailId(),
              CalendarEntityType.LOAN_RECALCULATION_REST_DETAIL.getValue(),
              CalendarType.COLLECTION.getValue());

      Calendar calendarForInterestRecalculation = calendarInstanceForInterestRecalculation.getCalendar();
      calendarForInterestRecalculation.updateStartAndEndDate(loan.getDisbursementDate(),
          loan.getMaturityDate());
      this.calendarRepository.save(calendarForInterestRecalculation);
    }

  }

  private void postJournalEntries(final Loan loan, final List<Long> existingTransactionIds,
      final List<Long> existingReversedTransactionIds) {

    final MonetaryCurrency currency = loan.getCurrency();
    final Currency applicationCurrency = this.findDomainService.findCurrencyByCodeIfProvided(
        currency.getCode());
    boolean isAccountTransfer = false;
    final Map<String, Object> accountingBridgeData = loan.deriveAccountingBridgeData(
        applicationCurrency.toData(),
        existingTransactionIds, existingReversedTransactionIds, isAccountTransfer);
    this.journalEntryWritePlatformService.createJournalEntriesForLoan(accountingBridgeData);
  }

  private void createAndSaveLoanScheduleArchive(final Loan loan,
      ScheduleGeneratorDTO scheduleGeneratorDTO) {
    LoanRescheduleRequest loanRescheduleRequest = null;
    LoanScheduleModel loanScheduleModel = loan.regenerateScheduleModel(scheduleGeneratorDTO);
    List<LoanRepaymentScheduleInstallment> installments = retrieveRepaymentScheduleFromModel(
        loanScheduleModel);
    loanScheduleHistoryWriteService.createAndSaveLoanScheduleArchive(installments, loan,
        loanRescheduleRequest);
  }

  private List<LoanRepaymentScheduleInstallment> retrieveRepaymentScheduleFromModel(
      LoanScheduleModel model) {
    final List<LoanRepaymentScheduleInstallment> installments = new ArrayList<>();
    for (final LoanScheduleModelPeriod scheduledLoanInstallment : model.getPeriods()) {
      if (scheduledLoanInstallment.isRepaymentPeriod()) {
        final LoanRepaymentScheduleInstallment installment = new LoanRepaymentScheduleInstallment(
            null,
            scheduledLoanInstallment.periodNumber(), scheduledLoanInstallment.periodFromDate(),
            scheduledLoanInstallment.periodDueDate(), scheduledLoanInstallment.principalDue(),
            scheduledLoanInstallment.interestDue(), scheduledLoanInstallment.feeChargesDue(),
            scheduledLoanInstallment.penaltyChargesDue(),
            scheduledLoanInstallment.isRecalculatedInterestComponent(),
            scheduledLoanInstallment.getLoanCompoundingDetails());
        installments.add(installment);
      }
    }
    return installments;
  }

  private void updateLoanCounters(final Loan loan, final LocalDate actualDisbursementDate) {
    final List<Loan> loansToUpdateForLoanCounter = this.loanRepository
        .getClientOrJLGLoansDisbursedAfter(actualDisbursementDate, loan.getClientId());
    final Integer newLoanCounter = getNewClientOrJLGLoanCounter(loan);
    final Integer newLoanProductCounter = getNewClientOrJLGLoanProductCounter(loan);
    updateLoanCounter(loan, loansToUpdateForLoanCounter, newLoanCounter, newLoanProductCounter);
  }

  private void updateLoanCounter(final Loan loan, final List<Loan> loansToUpdateForLoanCounter,
      Integer newLoanCounter,
      Integer newLoanProductCounter) {

    final boolean includeInBorrowerCycle = loan.loanProduct().isIncludeInBorrowerCycle();
    for (final Loan loanToUpdate : loansToUpdateForLoanCounter) {
      // Update client loan counter if loan product includeInBorrowerCycle
      // is true
      if (loanToUpdate.loanProduct().isIncludeInBorrowerCycle()) {
        Integer currentLoanCounter =
            loanToUpdate.getCurrentLoanCounter() == null ? 1 : loanToUpdate.getCurrentLoanCounter();
        if (newLoanCounter > currentLoanCounter) {
          newLoanCounter = currentLoanCounter;
        }
        loanToUpdate.updateClientLoanCounter(++currentLoanCounter);
      }

      if (loanToUpdate.loanProduct().getId().equals(loan.loanProduct().getId())) {
        Integer loanProductLoanCounter = loanToUpdate.getLoanProductLoanCounter();
        if (newLoanProductCounter > loanProductLoanCounter) {
          newLoanProductCounter = loanProductLoanCounter;
        }
        loanToUpdate.updateLoanProductLoanCounter(++loanProductLoanCounter);
      }
    }
    loan.updateClientLoanCounter(includeInBorrowerCycle ? newLoanCounter : null);
    loan.updateLoanProductLoanCounter(newLoanProductCounter);
    this.loanRepository.saveAll(loansToUpdateForLoanCounter);
  }

  private Integer getNewClientOrJLGLoanCounter(final Loan loan) {

    Integer maxClientLoanCounter = this.loanRepository.getMaxClientOrJLGLoanCounter(
        loan.getClientId());
    if (maxClientLoanCounter == null) {
      maxClientLoanCounter = 1;
    } else {
      maxClientLoanCounter = maxClientLoanCounter + 1;
    }
    return maxClientLoanCounter;
  }

  private Integer getNewClientOrJLGLoanProductCounter(final Loan loan) {

    Integer maxLoanProductLoanCounter = this.loanRepository.getMaxClientOrJLGLoanProductCounter(
        loan.loanProduct().getId(),
        loan.getClientId());
    if (maxLoanProductLoanCounter == null) {
      maxLoanProductLoanCounter = 1;
    } else {
      maxLoanProductLoanCounter = maxLoanProductLoanCounter + 1;
    }
    return maxLoanProductLoanCounter;
  }

  private void syncExpectedDateWithActualDisbursementDate(final Loan loan,
      LocalDate actualDisbursementDate) {
    if (!loan.getExpectedDisbursedOnLocalDate().equals(actualDisbursementDate)) {
      throw new DateMismatchException(actualDisbursementDate,
          loan.getExpectedDisbursedOnLocalDate());
    }
  }

  private void checkClientOrGroupActive(final Loan loan) {
    final Customer client = loan.client();
    if (client != null && (!client.isActive())) {
      throw new BizException("The Client with id `" + client.getId() + "` is not active");
    }
  }
}
