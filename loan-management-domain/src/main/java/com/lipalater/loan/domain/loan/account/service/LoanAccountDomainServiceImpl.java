package com.lipalater.loan.domain.loan.account.service;

import com.lipalater.loan.domain.accounting.model.AccountTransferTransaction;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.AccountTransferTransactionRepository;
import com.lipalater.loan.domain.accounting.service.JournalEntryWritePlatformService;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.domain.loan.account.data.PostDatedChecksStatus;
import com.lipalater.loan.domain.loan.account.data.ScheduleGeneratorDTO;
import com.lipalater.loan.domain.loan.account.model.ChangedTransactionDetail;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.LoanTransactionToRepaymentScheduleMapping;
import com.lipalater.loan.domain.loan.account.model.PostDatedChecks;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.account.repository.PostDatedChecksRepository;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.transaction.repository.LoanTransactionRepository;
import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.loan.enums.LoanTransactionType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoanAccountDomainServiceImpl implements LoanAccountDomainService {

  private final ConfigurationDomainService configurationDomainService;

  private final LoanAccrualService loanAccrualService;

  private final FindDomainService findDomainService;

  private final LoanUtilService loanUtilService;

  private final LoanTransactionRepository loanTransactionRepository;

  private final LoanRepository loanRepository;

  private final NoteRepository noteRepository;

  private final PostDatedChecksRepository postDatedChecksRepository;

  private final AccountTransferTransactionRepository accountTransferTransactionRepository;

  private final JournalEntryWritePlatformService journalEntryWritePlatformService;

  @Override
  public void recalculateAccruals(Loan loan) {
    boolean isInterestCalculationHappened = loan.repaymentScheduleDetail()
        .isInterestRecalculationEnabled();
    recalculateAccruals(loan, isInterestCalculationHappened);
  }

  @Override
  public void recalculateAccruals(Loan loan, boolean isInterestCalculationHappened) {
    LocalDate accruedTill = loan.getAccruedTill();
    if (!Boolean.TRUE.equals(loan.isPeriodicAccrualAccountingEnabledOnLoanProduct())
        || !isInterestCalculationHappened
        || accruedTill == null || loan.getIsNpa() || !loan.status().isActive()) {
      return;
    }

    boolean isOrganisationDateEnabled = this.configurationDomainService.isOrganisationStartDateEnabled();
    LocalDate organisationStartDate = DateUtils.getBusinessLocalDate();
    if (isOrganisationDateEnabled) {
      organisationStartDate = this.configurationDomainService.retrieveOrganisationStartDate();
    }
    List<LoanScheduleAccrualData> loanScheduleAccrualDataList = new ArrayList<>();
    List<LoanRepaymentScheduleInstallment> installments = loan.getRepaymentScheduleInstallments();
    Long loanId = loan.getId();
    Long officeId = loan.getOfficeId();
    LocalDate accrualStartDate = null;
    PeriodFrequencyType repaymentFrequency = loan.repaymentScheduleDetail()
        .getRepaymentPeriodFrequencyType();
    Integer repayEvery = loan.repaymentScheduleDetail().getRepayEvery();
    LocalDate interestCalculatedFrom = loan.getInterestChargedFromDate();
    Long loanProductId = loan.productId();
    MonetaryCurrency currency = loan.getCurrency();
    Currency applicationCurrency = this.findDomainService.findCurrencyByCodeIfProvided(
        currency.getCode());
    CurrencyDto currencyData = applicationCurrency.toData();
    Set<LoanCharge> loanCharges = loan.charges();

    for (LoanRepaymentScheduleInstallment installment : installments) {
      if (installment.getDueDate().isAfter(loan.getMaturityDate())) {
        accruedTill = DateUtils.getBusinessLocalDate();
      }
      if (!isOrganisationDateEnabled || organisationStartDate.isBefore(installment.getDueDate())) {
        generateLoanScheduleAccrualData(accruedTill, loanScheduleAccrualDataList, loanId, officeId,
            accrualStartDate,
            repaymentFrequency, repayEvery, interestCalculatedFrom, loanProductId, currency,
            currencyData, loanCharges,
            installment);
      }
    }

    if (!loanScheduleAccrualDataList.isEmpty()) {
      try {
        this.loanAccrualService.addPeriodicAccruals(accruedTill, loanScheduleAccrualDataList);
      } catch (Exception e) {
        String globalisationMessageCode = "error.msg.accrual.exception";
        throw new BizException(globalisationMessageCode, e.getMessage(), e);
      }
    }
  }

  @Override
  public LoanTransaction makeRepayment(LoanTransactionType repaymentTransactionType, Loan loan,
      LocalDate transactionDate, BigDecimal transactionAmount, PaymentDetail paymentDetail,
      String noteText, String txnExternalId, boolean isRecoveryRepayment, boolean isAccountTransfer,
      HolidayDetailDTO holidayDetailDto, Boolean isHolidayValidationDone,
      boolean isLoanToLoanTransfer) {
    final List<Long> existingTransactionIds = new ArrayList<>();
    final List<Long> existingReversedTransactionIds = new ArrayList<>();

    final Money repaymentAmount = Money.of(loan.getCurrency(), transactionAmount);
    LoanTransaction newRepaymentTransaction = null;
    if (isRecoveryRepayment) {
      newRepaymentTransaction = LoanTransaction.recoveryRepayment(loan.getOffice(), repaymentAmount,
          paymentDetail, transactionDate,
          txnExternalId);
    } else {
      newRepaymentTransaction = LoanTransaction.repaymentType(repaymentTransactionType,
          loan.getOffice(), repaymentAmount,
          paymentDetail, transactionDate, txnExternalId);
    }

    LocalDate recalculateFrom = null;
    if (loan.repaymentScheduleDetail().isInterestRecalculationEnabled()) {
      recalculateFrom = transactionDate;
    }
    final ScheduleGeneratorDTO scheduleGeneratorDTO = this.loanUtilService.buildScheduleGeneratorDTO(
        loan, recalculateFrom,
        holidayDetailDto);
    final ChangedTransactionDetail changedTransactionDetail = loan.makeRepayment(
        newRepaymentTransaction,
        new DefaultLoanLifecycleStateMachine(), existingTransactionIds,
        existingReversedTransactionIds, isRecoveryRepayment,
        scheduleGeneratorDTO, isHolidayValidationDone);
    loanTransactionRepository.save(newRepaymentTransaction);
    loanRepository.save(loan);
    if (changedTransactionDetail != null) {
      for (Map.Entry<Long, LoanTransaction> mapEntry : changedTransactionDetail.getNewTransactionMappings()
          .entrySet()) {
        loanTransactionRepository.save(mapEntry.getValue());
        // update loan with references to the newly created transactions
        loan.addLoanTransaction(mapEntry.getValue());
        updateLoanTransaction(mapEntry.getKey(), mapEntry.getValue());
      }
    }
    if (StringUtils.isNotBlank(noteText)) {
      final Note note = Note.loanTransactionNote(loan, newRepaymentTransaction, noteText);
      this.noteRepository.save(note);
    }
    postJournalEntries(loan, existingTransactionIds, existingReversedTransactionIds,
        isAccountTransfer, isLoanToLoanTransfer);
    recalculateAccruals(loan);
    if (loan.getLoanType().isIndividualAccount()) {
      // Mark Post Dated Check as paid.
      final Set<LoanTransactionToRepaymentScheduleMapping> loanTransactionToRepaymentScheduleMappings = newRepaymentTransaction
          .getLoanTransactionToRepaymentScheduleMappings();

      if (loanTransactionToRepaymentScheduleMappings != null) {
        for (LoanTransactionToRepaymentScheduleMapping loanTransactionToRepaymentScheduleMapping : loanTransactionToRepaymentScheduleMappings) {
          LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment = loanTransactionToRepaymentScheduleMapping
              .getLoanRepaymentScheduleInstallment();
          if (loanRepaymentScheduleInstallment != null) {
            final boolean isPaid = loanRepaymentScheduleInstallment.isNotFullyPaidOff();
            PostDatedChecks postDatedChecks = this.postDatedChecksRepository
                .findByLoanRepaymentScheduleInstallmentAndStatus(loanRepaymentScheduleInstallment,
                    0);

            if (postDatedChecks != null) {
              if (!isPaid) {
                postDatedChecks.setStatus(PostDatedChecksStatus.POST_DATED_CHECKS_PAID);
              } else {
                postDatedChecks.setStatus(PostDatedChecksStatus.POST_DATED_CHECKS_PENDING);
              }
              this.postDatedChecksRepository.save(postDatedChecks);
            } else {
              break;
            }
          }
        }
      }
    }

    return newRepaymentTransaction;
  }

  private void updateLoanTransaction(final Long loanTransactionId,
      final LoanTransaction newLoanTransaction) {
    final AccountTransferTransaction transferTransaction = this.accountTransferTransactionRepository.findByToLoanTransactionId(
        loanTransactionId);
    if (transferTransaction != null) {
      transferTransaction.updateToLoanTransaction(newLoanTransaction);
      this.accountTransferTransactionRepository.save(transferTransaction);
    }
  }


  @Override
  public LoanTransaction makeChargePayment(Loan loan, Long chargeId, LocalDate transactionDate,
      BigDecimal transactionAmount, PaymentDetail paymentDetail, String noteText,
      String txnExternalId, Integer transactionType, Integer installmentNumber) {

    return null;
  }

  @Override
  public void reverseTransfer(final LoanTransaction loanTransaction) {
    loanTransaction.reverse();
    this.loanTransactionRepository.save(loanTransaction);
  }

  private void postJournalEntries(final Loan loanAccount, final List<Long> existingTransactionIds,
      final List<Long> existingReversedTransactionIds, boolean isAccountTransfer,
      boolean isLoanToLoanTransfer) {

    final MonetaryCurrency currency = loanAccount.getCurrency();
    final Currency applicationCurrency = this.findDomainService.findCurrencyByCodeIfProvided(
        currency.getCode());
    final Map<String, Object> accountingBridgeData = loanAccount.deriveAccountingBridgeData(
        applicationCurrency.toData(),
        existingTransactionIds, existingReversedTransactionIds, isAccountTransfer);
    accountingBridgeData.put("isLoanToLoanTransfer", isLoanToLoanTransfer);
    this.journalEntryWritePlatformService.createJournalEntriesForLoan(accountingBridgeData);
  }

  private void generateLoanScheduleAccrualData(final LocalDate accruedTill,
      final Collection<LoanScheduleAccrualData> loanScheduleAccrualDataList, final Long loanId,
      Long officeId,
      final LocalDate accrualStartDate, final PeriodFrequencyType repaymentFrequency,
      final Integer repayEvery,
      final LocalDate interestCalculatedFrom, final Long loanProductId,
      final MonetaryCurrency currency,
      final CurrencyDto currencyData, final Set<LoanCharge> loanCharges,
      final LoanRepaymentScheduleInstallment installment) {

    if (!accruedTill.isBefore(installment.getDueDate()) || accruedTill.isAfter(
        installment.getFromDate())) {
      BigDecimal dueDateFeeIncome = BigDecimal.ZERO;
      BigDecimal dueDatePenaltyIncome = BigDecimal.ZERO;
      LocalDate chargesTillDate = installment.getDueDate();
      if (!accruedTill.isAfter(installment.getDueDate())) {
        chargesTillDate = accruedTill;
      }

      for (final LoanCharge loanCharge : loanCharges) {
        if (loanCharge.isDueForCollectionFromAndUpToAndIncluding(installment.getFromDate(),
            chargesTillDate)) {
          if (loanCharge.isFeeCharge()) {
            dueDateFeeIncome = dueDateFeeIncome.add(loanCharge.amount());
          } else if (loanCharge.isPenaltyCharge()) {
            dueDatePenaltyIncome = dueDatePenaltyIncome.add(loanCharge.amount());
          }
        }
      }
      LoanScheduleAccrualData accrualData = new LoanScheduleAccrualData(loanId, officeId,
          installment.getInstallmentNumber(),
          accrualStartDate, repaymentFrequency, repayEvery, installment.getDueDate(),
          installment.getFromDate(),
          installment.getId(), loanProductId, installment.getInterestCharged(currency).getAmount(),
          installment.getFeeChargesCharged(currency).getAmount(),
          installment.getPenaltyChargesCharged(currency).getAmount(),
          installment.getInterestAccrued(currency).getAmount(),
          installment.getFeeAccrued(currency).getAmount(),
          installment.getPenaltyAccrued(currency).getAmount(), currencyData, interestCalculatedFrom,
          installment.getInterestWaived(currency).getAmount());
      loanScheduleAccrualDataList.add(accrualData);

    }
  }
}
