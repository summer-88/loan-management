package com.lipalater.loan.domain.loan.account.data;

import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;


/**
 * Immutable data object for loan charge data.
 */
public class LoanChargeData {

  private final Long id;
  private final Long chargeId;
  private final String name;
  private final ChargeTimeType chargeTimeType;

  private final LocalDate dueDate;

  private final ChargeCalculationType chargeCalculationType;

  private final BigDecimal percentage;

  private final BigDecimal amountPercentageAppliedTo;

  private final CurrencyDto currency;

  private final BigDecimal amount;

  private final BigDecimal amountPaid;
  private final BigDecimal amountWaived;
  private final BigDecimal amountWrittenOff;

  private final BigDecimal amountOutstanding;

  private final BigDecimal amountOrPercentage;
  private final boolean penalty;

  private final ChargePaymentMode chargePaymentMode;

  private final boolean paid;

  private final boolean waived;

  private final boolean chargePayable;

  private final Long loanId;

  private final BigDecimal minCap;

  private final BigDecimal maxCap;

  private final Collection<LoanInstallmentChargeData> installmentChargeData;

  private BigDecimal amountAccrued;

  private BigDecimal amountUnrecognized;

  private String externalId;

  public LoanChargeData(final Long id, final Long chargeId, final String name,
      final CurrencyDto currency, final BigDecimal amount,
      final BigDecimal amountPaid, final BigDecimal amountWaived, final BigDecimal amountWrittenOff,
      final BigDecimal amountOutstanding, final ChargeTimeType chargeTimeType,
      final LocalDate dueDate,
      final ChargeCalculationType chargeCalculationType, final BigDecimal percentage,
      final BigDecimal amountPercentageAppliedTo,
      final boolean penalty, final ChargePaymentMode chargePaymentMode, final boolean paid,
      final boolean waived, final Long loanId,
      final BigDecimal minCap, final BigDecimal maxCap, final BigDecimal amountOrPercentage,
      Collection<LoanInstallmentChargeData> installmentChargeData, final String externalId) {
    this.id = id;
    this.chargeId = chargeId;
    this.name = name;
    this.currency = currency;
    this.amount = amount;
    this.amountPaid = amountPaid;
    this.amountWaived = amountWaived;
    this.amountWrittenOff = amountWrittenOff;
    this.amountOutstanding = amountOutstanding;
    this.chargeTimeType = chargeTimeType;
    this.dueDate = dueDate;
    this.chargeCalculationType = chargeCalculationType;
    this.percentage = percentage;
    this.amountPercentageAppliedTo = amountPercentageAppliedTo;
    this.penalty = penalty;
    this.chargePaymentMode = chargePaymentMode;
    this.paid = paid;
    this.waived = waived;
    this.minCap = minCap;
    this.maxCap = maxCap;
    if (amountOrPercentage == null) {
      if (chargeCalculationType != null && chargeCalculationType.getValue() > 1) {
        this.amountOrPercentage = this.percentage;
      } else {
        this.amountOrPercentage = amount;
      }
    } else {
      this.amountOrPercentage = amountOrPercentage;
    }

    this.chargePayable = isChargePayable();
    this.loanId = loanId;
    this.installmentChargeData = installmentChargeData;
    this.amountAccrued = null;
    this.amountUnrecognized = null;
    this.externalId = externalId;
  }

  private LoanChargeData(final Long id, final Long chargeId, final String name,
      final CurrencyDto currency, final BigDecimal amount,
      final BigDecimal percentage, final ChargeTimeType chargeTimeType,
      final ChargeCalculationType chargeCalculationType,
      final boolean penalty, final ChargePaymentMode chargePaymentMode, final boolean paid,
      final boolean waived, final Long loanId, final BigDecimal minCap, final BigDecimal maxCap,
      final BigDecimal amountOrPercentage,
      Collection<LoanInstallmentChargeData> installmentChargeData) {
    this.id = id;
    this.chargeId = chargeId;
    this.name = name;
    this.currency = currency;
    this.amount = amount;
    this.amountPaid = BigDecimal.ZERO;
    this.amountWaived = BigDecimal.ZERO;
    this.amountWrittenOff = BigDecimal.ZERO;
    this.amountOutstanding = amount;
    this.chargeTimeType = chargeTimeType;
    this.dueDate = null;
    this.chargeCalculationType = chargeCalculationType;
    this.percentage = percentage;
    this.amountPercentageAppliedTo = null;
    this.penalty = penalty;
    this.chargePaymentMode = chargePaymentMode;
    this.paid = paid;
    this.waived = waived;

    if (amountOrPercentage == null) {
      if (chargeCalculationType != null && chargeCalculationType.getValue() > 1) {
        this.amountOrPercentage = this.percentage;
      } else {
        this.amountOrPercentage = amount;
      }
    } else {
      this.amountOrPercentage = amountOrPercentage;
    }

    this.chargePayable = isChargePayable();
    this.loanId = loanId;
    this.minCap = minCap;
    this.maxCap = maxCap;
    this.installmentChargeData = installmentChargeData;
    this.amountAccrued = null;
    this.amountUnrecognized = null;
  }

  public LoanChargeData(final Long id, final LocalDate dueAsOfDate,
      final BigDecimal amountOutstanding, ChargeTimeType chargeTimeType,
      final Long loanId, Collection<LoanInstallmentChargeData> installmentChargeData) {
    this.id = id;
    this.chargeId = null;
    this.name = null;
    this.currency = null;
    this.amount = null;
    this.amountPaid = null;
    this.amountWaived = null;
    this.amountWrittenOff = null;
    this.amountOutstanding = amountOutstanding;
    this.chargeTimeType = chargeTimeType;
    this.dueDate = dueAsOfDate;
    this.chargeCalculationType = null;
    this.percentage = null;
    this.amountPercentageAppliedTo = null;
    this.penalty = false;
    this.chargePaymentMode = null;
    this.paid = false;
    this.waived = false;
    this.amountOrPercentage = null;
    this.chargePayable = false;
    this.loanId = loanId;
    this.minCap = null;
    this.maxCap = null;
    this.installmentChargeData = installmentChargeData;
    this.amountAccrued = null;
    this.amountUnrecognized = null;
  }

  public LoanChargeData(final Long id, final Long chargeId, final LocalDate dueAsOfDate,
      ChargeTimeType chargeTimeType,
      final BigDecimal amount, final BigDecimal amountAccrued, final BigDecimal amountWaived,
      final boolean penalty) {
    this.id = id;
    this.chargeId = chargeId;
    this.name = null;
    this.currency = null;
    this.amount = amount;
    this.amountPaid = null;
    this.amountWaived = amountWaived;
    this.amountWrittenOff = null;
    this.amountOutstanding = null;
    this.chargeTimeType = chargeTimeType;
    this.dueDate = dueAsOfDate;
    this.chargeCalculationType = null;
    this.percentage = null;
    this.amountPercentageAppliedTo = null;
    this.penalty = penalty;
    this.chargePaymentMode = null;
    this.paid = false;
    this.waived = false;
    this.amountOrPercentage = null;
    this.chargePayable = false;
    this.loanId = null;
    this.minCap = null;
    this.maxCap = null;
    this.installmentChargeData = null;
    this.amountAccrued = amountAccrued;
    this.amountUnrecognized = null;
  }

  public LoanChargeData(final BigDecimal amountUnrecognized, final LoanChargeData chargeData) {
    this.id = chargeData.id;
    this.chargeId = chargeData.chargeId;
    this.name = null;
    this.currency = null;
    this.amount = chargeData.amount;
    this.amountPaid = null;
    this.amountWaived = chargeData.amountWaived;
    this.amountWrittenOff = null;
    this.amountOutstanding = null;
    this.chargeTimeType = chargeData.chargeTimeType;
    this.dueDate = chargeData.dueDate;
    this.chargeCalculationType = null;
    this.percentage = null;
    this.amountPercentageAppliedTo = null;
    this.penalty = chargeData.penalty;
    this.chargePaymentMode = null;
    this.paid = false;
    this.waived = false;
    this.amountOrPercentage = null;
    this.chargePayable = false;
    this.loanId = null;
    this.minCap = null;
    this.maxCap = null;
    this.installmentChargeData = null;
    this.amountAccrued = chargeData.amountAccrued;
    this.amountUnrecognized = amountUnrecognized;
  }

  public LoanChargeData(LoanChargeData chargeData,
      Collection<LoanInstallmentChargeData> installmentChargeData) {
    this.id = chargeData.id;
    this.chargeId = chargeData.chargeId;
    this.name = chargeData.name;
    this.currency = chargeData.currency;
    this.amount = chargeData.amount;
    this.amountPaid = chargeData.amountPaid;
    this.amountWaived = chargeData.amountWaived;
    this.amountWrittenOff = chargeData.amountWrittenOff;
    this.amountOutstanding = chargeData.amountOutstanding;
    this.chargeTimeType = chargeData.chargeTimeType;
    this.dueDate = chargeData.dueDate;
    this.chargeCalculationType = chargeData.chargeCalculationType;
    this.percentage = chargeData.percentage;
    this.amountPercentageAppliedTo = chargeData.amountPercentageAppliedTo;
    this.penalty = chargeData.penalty;
    this.chargePaymentMode = chargeData.chargePaymentMode;
    this.paid = chargeData.paid;
    this.waived = chargeData.waived;
    this.minCap = chargeData.minCap;
    this.maxCap = chargeData.maxCap;
    this.amountOrPercentage = chargeData.amountOrPercentage;
    this.chargePayable = chargeData.chargePayable;
    this.loanId = chargeData.loanId;
    this.installmentChargeData = installmentChargeData;
    this.amountAccrued = chargeData.amountAccrued;
    this.amountUnrecognized = chargeData.amountUnrecognized;
    this.externalId = chargeData.externalId;
  }

  public LoanChargeData(final Long id, final LocalDate dueAsOfDate, final BigDecimal amount,
      final ChargeCalculationType chargeCalculationType,
      final ChargeTimeType chargeTimeType) {
    this.id = null;
    this.chargeId = id;
    this.name = null;
    this.currency = null;
    this.amount = amount;
    this.amountPaid = null;
    this.amountWaived = null;
    this.amountWrittenOff = null;
    this.amountOutstanding = null;
    this.chargeTimeType = chargeTimeType;
    this.dueDate = dueAsOfDate;
    this.chargeCalculationType = chargeCalculationType;
    this.percentage = null;
    this.amountPercentageAppliedTo = null;
    this.penalty = false;
    this.chargePaymentMode = null;
    this.paid = false;
    this.waived = false;
    this.amountOrPercentage = null;
    this.chargePayable = false;
    this.loanId = null;
    this.minCap = null;
    this.maxCap = null;
    this.installmentChargeData = null;
    this.amountAccrued = null;
    this.amountUnrecognized = null;
  }

  public LoanChargeData(final Long id, final LocalDate dueAsOfDate,
      final BigDecimal amountOrPercentage) {
    this.id = id;
    this.chargeId = null;
    this.name = null;
    this.currency = null;
    this.amount = null;
    this.amountPaid = null;
    this.amountWaived = null;
    this.amountWrittenOff = null;
    this.amountOutstanding = null;
    this.chargeTimeType = null;
    this.dueDate = dueAsOfDate;
    this.chargeCalculationType = null;
    this.percentage = null;
    this.amountPercentageAppliedTo = null;
    this.penalty = false;
    this.chargePaymentMode = null;
    this.paid = false;
    this.waived = false;
    this.amountOrPercentage = amountOrPercentage;
    this.chargePayable = false;
    this.loanId = null;
    this.minCap = null;
    this.maxCap = null;
    this.installmentChargeData = null;
    this.amountAccrued = null;
    this.amountUnrecognized = null;
  }

  /**
   * used when populating with details from charge definition (for crud on charges)
   */
  public static LoanChargeData newLoanChargeDetails(final Long chargeId, final String name,
      final CurrencyDto currency,
      final BigDecimal amount, final BigDecimal percentage, final ChargeTimeType chargeTimeType,
      final ChargeCalculationType chargeCalculationType, final boolean penalty,
      final ChargePaymentMode chargePaymentMode,
      final BigDecimal minCap, final BigDecimal maxCap) {
    return new LoanChargeData(null, chargeId, name, currency, amount, percentage, chargeTimeType,
        chargeCalculationType, penalty,
        chargePaymentMode, false, false, null, minCap, maxCap, null, null);
  }

  public boolean isChargePayable() {
    boolean isAccountTransfer = false;
    if (this.chargePaymentMode != null) {
      isAccountTransfer = ChargePaymentMode.fromInt(this.chargePaymentMode.getValue())
          .isPaymentModeAccountTransfer();
    }
    return isAccountTransfer && !this.paid && !this.waived;
  }

  public Long getId() {
    return this.id;
  }

  public LocalDate getDueDate() {
    return this.dueDate;
  }

  public Long getLoanId() {
    return this.loanId;
  }

  public BigDecimal getAmountOutstanding() {
    return this.amountOutstanding;
  }

  public boolean isInstallmentFee() {
    boolean isInstalmentFee = false;
    if (this.chargeTimeType != null) {
      isInstalmentFee = ChargeTimeType.fromInt(this.chargeTimeType.getValue())
          .isInstalmentFee();
    }
    return isInstalmentFee;
  }

  public ChargeCalculationType getChargeCalculationType() {
    return chargeCalculationType;
  }

  public BigDecimal amountOrPercentage() {
    return this.amountOrPercentage;
  }

  public Collection<LoanInstallmentChargeData> getInstallmentChargeData() {
    return this.installmentChargeData;
  }

  public boolean isPenalty() {
    return this.penalty;
  }

  public BigDecimal getAmount() {
    return this.amount;
  }

  public BigDecimal getAmountAccrued() {
    return this.amountAccrued;
  }

  public void updateAmountAccrued(BigDecimal amountAccrued) {
    this.amountAccrued = amountAccrued;
  }

  public Long getChargeId() {
    return this.chargeId;
  }

  public BigDecimal getAmountWaived() {
    return this.amountWaived;
  }

  public BigDecimal getAmountUnrecognized() {
    return this.amountUnrecognized;
  }

  public String getExternalId() {
    return externalId;
  }
}
