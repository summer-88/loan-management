package com.lipalater.loan.domain.loan.account.service;

import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoanAccountDomainServiceImpl implements LoanAccountDomainService {

  private final ConfigurationDomainService configurationDomainService;

  private final LoanAccrualService loanAccrualService;

  private final FindDomainService findDomainService;

  @Override
  public void recalculateAccruals(Loan loan) {
    boolean isInterestCalculationHappened = loan.repaymentScheduleDetail()
        .isInterestRecalculationEnabled();
    recalculateAccruals(loan, isInterestCalculationHappened);
  }

  @Override
  public void recalculateAccruals(Loan loan, boolean isInterestCalculationHappened) {
    LocalDate accruedTill = loan.getAccruedTill();
    if (!loan.isPeriodicAccrualAccountingEnabledOnLoanProduct() || !isInterestCalculationHappened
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

  private void generateLoanScheduleAccrualData(final LocalDate accruedTill,
      final Collection<LoanScheduleAccrualData> loanScheduleAccrualDataList, final Long loanId,
      Long officeId,
      final LocalDate accrualStartDate, final PeriodFrequencyType repaymentFrequency,
      final Integer repayEvery,
      final LocalDate interestCalculatedFrom, final Long loanProductId,
      final MonetaryCurrency currency,
      final CurrencyDto currencyData, final Set<LoanCharge> loanCharges,
      final LoanRepaymentScheduleInstallment installment) {

    if (!accruedTill.isBefore(installment.getDueDate())
        || (accruedTill.isAfter(installment.getFromDate()) && !accruedTill.isAfter(
        installment.getDueDate()))) {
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
