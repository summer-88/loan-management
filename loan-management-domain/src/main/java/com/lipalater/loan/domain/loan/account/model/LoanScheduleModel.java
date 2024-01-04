package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.account.data.LoanScheduleData;
import com.lipalater.loan.domain.loan.account.data.LoanSchedulePeriodData;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;


/**
 * Domain representation of a Loan Schedule (not used for persistence)
 */
public final class LoanScheduleModel {

  private final Collection<LoanScheduleModelPeriod> periods;
  private final Currency applicationCurrency;
  private final int loanTermInDays;
  private final Money totalPrincipalDisbursed;
  private final BigDecimal totalPrincipalExpected;
  private final BigDecimal totalPrincipalPaid;
  private final BigDecimal totalInterestCharged;
  private final BigDecimal totalFeeChargesCharged;
  private final BigDecimal totalPenaltyChargesCharged;
  private final BigDecimal totalRepaymentExpected;
  private final BigDecimal totalOutstanding;

  private LoanScheduleModel(final Collection<LoanScheduleModelPeriod> periods,
      final Currency applicationCurrency,
      final int loanTermInDays, final Money principalDisbursed,
      final BigDecimal totalPrincipalExpected,
      final BigDecimal totalPrincipalPaid, final BigDecimal totalInterestCharged,
      final BigDecimal totalFeeChargesCharged,
      final BigDecimal totalPenaltyChargesCharged, final BigDecimal totalRepaymentExpected,
      final BigDecimal totalOutstanding) {
    this.periods = periods;
    this.applicationCurrency = applicationCurrency;
    this.loanTermInDays = loanTermInDays;
    this.totalPrincipalDisbursed = principalDisbursed;
    this.totalPrincipalExpected = totalPrincipalExpected;
    this.totalPrincipalPaid = totalPrincipalPaid;
    this.totalInterestCharged = totalInterestCharged;
    this.totalFeeChargesCharged = totalFeeChargesCharged;
    this.totalPenaltyChargesCharged = totalPenaltyChargesCharged;
    this.totalRepaymentExpected = totalRepaymentExpected;
    this.totalOutstanding = totalOutstanding;
  }

  public static LoanScheduleModel from(final Collection<LoanScheduleModelPeriod> periods,
      final Currency applicationCurrency,
      final int loanTermInDays, final Money principalDisbursed,
      final BigDecimal totalPrincipalExpected,
      final BigDecimal totalPrincipalPaid, final BigDecimal totalInterestCharged,
      final BigDecimal totalFeeChargesCharged,
      final BigDecimal totalPenaltyChargesCharged, final BigDecimal totalRepaymentExpected,
      final BigDecimal totalOutstanding) {

    return new LoanScheduleModel(periods, applicationCurrency, loanTermInDays, principalDisbursed,
        totalPrincipalExpected,
        totalPrincipalPaid, totalInterestCharged, totalFeeChargesCharged,
        totalPenaltyChargesCharged, totalRepaymentExpected,
        totalOutstanding);
  }

  public static LoanScheduleModel withOverdueChargeUpdation(
      final Collection<LoanScheduleModelPeriod> periods,
      final LoanScheduleModel loanScheduleModel, final BigDecimal totalPenaltyChargesCharged) {

    return new LoanScheduleModel(periods, loanScheduleModel.applicationCurrency,
        loanScheduleModel.loanTermInDays,
        loanScheduleModel.totalPrincipalDisbursed, loanScheduleModel.totalPrincipalExpected,
        loanScheduleModel.totalPrincipalPaid,
        loanScheduleModel.totalInterestCharged, loanScheduleModel.totalFeeChargesCharged,
        totalPenaltyChargesCharged,
        loanScheduleModel.totalRepaymentExpected, loanScheduleModel.totalOutstanding);
  }

  public static LoanScheduleModel withLoanScheduleModelPeriods(
      final Collection<LoanScheduleModelPeriod> periods,
      final LoanScheduleModel loanScheduleModel) {

    return new LoanScheduleModel(periods, loanScheduleModel.applicationCurrency,
        loanScheduleModel.loanTermInDays,
        loanScheduleModel.totalPrincipalDisbursed, loanScheduleModel.totalPrincipalExpected,
        loanScheduleModel.totalPrincipalPaid,
        loanScheduleModel.totalInterestCharged, loanScheduleModel.totalFeeChargesCharged,
        loanScheduleModel.totalPenaltyChargesCharged, loanScheduleModel.totalRepaymentExpected,
        loanScheduleModel.totalOutstanding);
  }

  public LoanScheduleData toData() {

    final int decimalPlaces = this.totalPrincipalDisbursed.getCurrencyDigitsAfterDecimal();
    final Integer inMultiplesOf = this.totalPrincipalDisbursed.getCurrencyInMultiplesOf();
    final CurrencyDto currency = this.applicationCurrency.toData(decimalPlaces, inMultiplesOf);

    final Collection<LoanSchedulePeriodData> periodsData = new ArrayList<>();
    for (final LoanScheduleModelPeriod modelPeriod : this.periods) {
      periodsData.add(modelPeriod.toData());
    }

    final BigDecimal totalWaived = null;
    final BigDecimal totalWrittenOff = null;
    final BigDecimal totalRepayment = null;
    final BigDecimal totalPaidInAdvance = null;
    final BigDecimal totalPaidLate = null;

    return new LoanScheduleData(currency, periodsData, this.loanTermInDays,
        this.totalPrincipalDisbursed.getAmount(),
        this.totalPrincipalExpected, this.totalPrincipalPaid, this.totalInterestCharged,
        this.totalFeeChargesCharged,
        this.totalPenaltyChargesCharged, totalWaived, totalWrittenOff, this.totalRepaymentExpected,
        totalRepayment,
        totalPaidInAdvance, totalPaidLate, this.totalOutstanding);
  }

  public Collection<LoanScheduleModelPeriod> getPeriods() {
    return this.periods;
  }

  public BigDecimal getTotalPenaltyChargesCharged() {
    return this.totalPenaltyChargesCharged;
  }

  public BigDecimal getTotalInterestCharged() {
    return this.totalInterestCharged;
  }

}
