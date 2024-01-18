package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.exception.LoanChargeWithoutMandatoryFieldException;
import com.lipalater.loan.domain.loan.account.command.LoanChargeCommand;
import com.lipalater.loan.domain.loan.comp.MoneyHelper;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.math.BigDecimal;
import java.math.MathContext;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_charge", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"external_id"}, name = "external_id")})
public class LoanCharge extends AuditableEntity<LoanCharge> {

  @Serial
  private static final long serialVersionUID = 2284190777005684237L;
  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", referencedColumnName = "id", nullable = false)
  private Loan loan;
  @ManyToOne(optional = false)
  @JoinColumn(name = "charge_id", referencedColumnName = "id", nullable = false)
  private ChargeProduct charge;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_time_type", nullable = false)
  private ChargeTimeType chargeTime;
  @Column(name = "due_for_collection_as_of_date")
  private LocalDate dueDate;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_calculation_type")
  private ChargeCalculationType chargeCalculation;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_payment_mode")
  private ChargePaymentMode chargePaymentMode;
  @Column(name = "calculation_percentage", scale = 6, precision = 19)
  private BigDecimal percentage;
  @Column(name = "calculation_on_amount", scale = 6, precision = 19)
  private BigDecimal amountPercentageAppliedTo;
  @Column(name = "charge_amount_or_percentage", scale = 6, precision = 19, nullable = false)
  private BigDecimal amountOrPercentage;
  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;
  @Column(name = "amount_paid_derived", scale = 6, precision = 19)
  private BigDecimal amountPaid;
  @Column(name = "amount_waived_derived", scale = 6, precision = 19)
  private BigDecimal amountWaived;
  @Column(name = "amount_writtenoff_derived", scale = 6, precision = 19)
  private BigDecimal amountWrittenOff;
  @Column(name = "amount_outstanding_derived", scale = 6, precision = 19, nullable = false)
  private BigDecimal amountOutstanding;
  @Column(name = "is_penalty", nullable = false)
  private boolean penaltyCharge = false;
  @Column(name = "is_paid_derived", nullable = false)
  private boolean paid = false;
  @Column(name = "waived", nullable = false)
  private boolean waived = false;
  @Column(name = "min_cap", scale = 6, precision = 19)
  private BigDecimal minCap;
  @Column(name = "max_cap", scale = 6, precision = 19)
  private BigDecimal maxCap;
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanCharge", orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanInstallmentCharge> loanInstallmentCharge = new HashSet<>();
  @Column(name = "is_active", nullable = false)
  private boolean active = true;
  @Column(name = "external_id")
  private String externalId;
  @OneToOne(mappedBy = "loanCharge", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanOverdueInstallmentCharge overdueInstallmentCharge;
  @OneToOne(mappedBy = "loanCharge", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanTrancheDisbursementCharge loanTrancheDisbursementCharge;
  @OneToMany(mappedBy = "loanCharge", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanChargePaidBy> loanChargePaidBySet;


  public LoanCharge() {
    //
  }

  public LoanCharge(final Loan loan, final ChargeProduct chargeDefinition,
      final BigDecimal loanPrincipal, final BigDecimal amount,
      final ChargeTimeType chargeTime, final ChargeCalculationType chargeCalculation,
      final LocalDate dueDate,
      final ChargePaymentMode chargePaymentMode, final Integer numberOfRepayments,
      final BigDecimal loanCharge) {
    this.loan = loan;
    this.charge = chargeDefinition;
    this.penaltyCharge = chargeDefinition.isPenalty();
    this.minCap = chargeDefinition.getMinCap();
    this.maxCap = chargeDefinition.getMaxCap();

    this.chargeTime = chargeDefinition.getChargeTimeType();
    if (chargeTime != null) {
      this.chargeTime = chargeTime;
    }

    if (this.chargeTime.equals(ChargeTimeType.SPECIFIED_DUE_DATE)
        || this.chargeTime.equals(ChargeTimeType.OVERDUE_INSTALLMENT)) {

      if (dueDate == null) {
        final String defaultUserMessage = "Loan charge is missing due date.";
        throw new LoanChargeWithoutMandatoryFieldException("loanCharge", "dueDate",
            defaultUserMessage, chargeDefinition.getId(),
            chargeDefinition.getName());
      }

      this.dueDate = dueDate;
    } else {
      this.dueDate = null;
    }

    this.chargeCalculation = chargeDefinition.getChargeCalculationType();
    if (chargeCalculation != null) {
      this.chargeCalculation = chargeCalculation;
    }

    BigDecimal chargeAmount = chargeDefinition.getAmount();
    if (amount != null) {
      chargeAmount = amount;
    }

    this.chargePaymentMode = chargeDefinition.getChargePaymentMode();
    if (chargePaymentMode != null) {
      this.chargePaymentMode = chargePaymentMode;
    }

    populateDerivedFields(loanPrincipal, chargeAmount, numberOfRepayments, loanCharge);
    this.paid = determineIfFullyPaid();
  }

  /*
   * loanPrincipal is required for charges that are percentage based
   */
  public static LoanCharge createNewWithoutLoan(final ChargeProduct chargeDefinition,
      final BigDecimal loanPrincipal, final BigDecimal amount,
      final ChargeTimeType chargeTime, final ChargeCalculationType chargeCalculation,
      final LocalDate dueDate,
      final ChargePaymentMode chargePaymentMode, final Integer numberOfRepayments) {
    return new LoanCharge(null, chargeDefinition, loanPrincipal, amount, chargeTime,
        chargeCalculation, dueDate, chargePaymentMode,
        numberOfRepayments, BigDecimal.ZERO);
  }

  private static boolean isGreaterThanZero(final BigDecimal value) {
    return value.compareTo(BigDecimal.ZERO) > 0;
  }

  public static BigDecimal percentageOf(final BigDecimal value, final BigDecimal percentage) {

    BigDecimal percentageOf = BigDecimal.ZERO;

    if (isGreaterThanZero(value)) {
      final MathContext mc = new MathContext(8, MoneyHelper.getRoundingMode());
      final BigDecimal multiplicand = percentage.divide(BigDecimal.valueOf(100L), mc);
      percentageOf = value.multiply(multiplicand, mc);
    }
    return percentageOf;
  }

  private void populateDerivedFields(final BigDecimal amountPercentageAppliedTo,
      final BigDecimal chargeAmount,
      Integer numberOfRepayments, BigDecimal loanCharge) {

    switch (this.chargeCalculation) {
      case INVALID:
        this.percentage = null;
        this.amount = null;
        this.amountPercentageAppliedTo = null;
        this.amountPaid = null;
        this.amountOutstanding = BigDecimal.ZERO;
        this.amountWaived = null;
        this.amountWrittenOff = null;
        break;
      case FLAT:
        this.percentage = null;
        this.amountPercentageAppliedTo = null;
        this.amountPaid = null;
        if (isInstalmentFee()) {
          if (numberOfRepayments == null) {
            numberOfRepayments = this.loan.fetchNumberOfInstallmensAfterExceptions();
          }
          this.amount = chargeAmount.multiply(BigDecimal.valueOf(numberOfRepayments));
        } else {
          this.amount = chargeAmount;
        }
        this.amountOutstanding = this.amount;
        this.amountWaived = null;
        this.amountWrittenOff = null;
        break;
      case PERCENT_OF_AMOUNT, PERCENT_OF_AMOUNT_AND_INTEREST, PERCENT_OF_INTEREST:
        this.percentage = chargeAmount;
        this.amountPercentageAppliedTo = amountPercentageAppliedTo;
        if (loanCharge.compareTo(BigDecimal.ZERO) == 0) {
          loanCharge = percentageOf(this.amountPercentageAppliedTo);
        }
        this.amount = minimumAndMaximumCap(loanCharge);
        this.amountPaid = null;
        this.amountOutstanding = calculateOutstanding();
        this.amountWaived = null;
        this.amountWrittenOff = null;
        break;
      default:
        break;
    }
    this.amountOrPercentage = chargeAmount;
    if (this.loan != null && isInstalmentFee()) {
      updateInstallmentCharges();
    }
  }

  public void markAsFullyPaid() {
    this.amountPaid = this.amount;
    this.amountOutstanding = BigDecimal.ZERO;
    this.paid = true;
  }

  public boolean isFullyPaid() {
    return this.paid;
  }

  public void resetToOriginal(final MonetaryCurrency currency) {
    this.amountPaid = BigDecimal.ZERO;
    this.amountWaived = BigDecimal.ZERO;
    this.amountWrittenOff = BigDecimal.ZERO;
    this.amountOutstanding = calculateAmountOutstanding(currency);
    this.paid = false;
    this.waived = false;
    for (final LoanInstallmentCharge installmentCharge : this.loanInstallmentCharge) {
      installmentCharge.resetToOriginal(currency);
    }
  }

  public void resetPaidAmount(final MonetaryCurrency currency) {
    this.amountPaid = BigDecimal.ZERO;
    this.amountOutstanding = calculateAmountOutstanding(currency);
    this.paid = false;
    for (final LoanInstallmentCharge installmentCharge : this.loanInstallmentCharge) {
      installmentCharge.resetPaidAmount(currency);
    }
  }

  public void resetOutstandingAmount(final BigDecimal amountOutstanding) {
    this.amountOutstanding = amountOutstanding;
  }

  public Money waive(final MonetaryCurrency currency, final Integer loanInstallmentNumber) {
    if (isInstalmentFee()) {
      final LoanInstallmentCharge chargePerInstallment = getInstallmentLoanCharge(
          loanInstallmentNumber);
      final Money amountWaived = chargePerInstallment.waive(currency);
      if (this.amountWaived == null) {
        this.amountWaived = BigDecimal.ZERO;
      }
      this.amountWaived = this.amountWaived.add(amountWaived.getAmount());
      this.amountOutstanding = this.amountOutstanding.subtract(amountWaived.getAmount());
      if (determineIfFullyPaid()) {
        this.paid = false;
        this.waived = true;
      }
      return amountWaived;
    }
    this.amountWaived = this.amountOutstanding;
    this.amountOutstanding = BigDecimal.ZERO;
    this.paid = false;
    this.waived = true;
    return getAmountWaived(currency);

  }

  private BigDecimal calculateAmountOutstanding(final MonetaryCurrency currency) {
    return getAmount(currency).minus(getAmountWaived(currency)).minus(getAmountPaid(currency))
        .getAmount();
  }

  public void update(final Loan loan) {
    this.loan = loan;
  }

  public void update(final BigDecimal amount, final LocalDate dueDate,
      final BigDecimal loanPrincipal, Integer numberOfRepayments,
      BigDecimal loanCharge) {
    if (dueDate != null) {
      this.dueDate = dueDate;
    }

    if (amount != null) {
      switch (this.chargeCalculation) {
        case FLAT:
          if (isInstalmentFee()) {
            if (numberOfRepayments == null) {
              numberOfRepayments = this.loan.fetchNumberOfInstallmensAfterExceptions();
            }
            this.amount = amount.multiply(BigDecimal.valueOf(numberOfRepayments));
          } else {
            this.amount = amount;
          }
          break;
        case PERCENT_OF_AMOUNT:
        case PERCENT_OF_AMOUNT_AND_INTEREST:
        case PERCENT_OF_INTEREST:
        case PERCENT_OF_DISBURSEMENT_AMOUNT:
          this.percentage = amount;
          this.amountPercentageAppliedTo = loanPrincipal;
          if (loanCharge.compareTo(BigDecimal.ZERO) == 0) {
            loanCharge = percentageOf(this.amountPercentageAppliedTo);
          }
          this.amount = minimumAndMaximumCap(loanCharge);
          break;
        case INVALID:
        default:
          break;
      }
      this.amountOrPercentage = amount;
      this.amountOutstanding = calculateOutstanding();
      if (this.loan != null && isInstalmentFee()) {
        updateInstallmentCharges();
      }
    }
  }

  public void update(final BigDecimal amount, final LocalDate dueDate,
      final Integer numberOfRepayments) {
    BigDecimal amountPercentageAppliedTo = BigDecimal.ZERO;
    if (this.loan != null) {
      switch (this.chargeCalculation) {
        case PERCENT_OF_AMOUNT:
          // If charge type is specified due date and loan is multi
          // disburment loan.
          // Then we need to get as of this loan charge due date how
          // much amount disbursed.
          if (this.loan.isMultiDisburmentLoan() && this.isSpecifiedDueDate()) {
            for (final LoanDisbursementDetails loanDisbursementDetails : this.loan.getDisbursementDetails()) {
              if (!loanDisbursementDetails.expectedDisbursementDate().isAfter(this.getDueDate())) {
                amountPercentageAppliedTo = amountPercentageAppliedTo.add(
                    loanDisbursementDetails.principal());
              }
            }
          } else {
            amountPercentageAppliedTo = this.loan.getPrincipal().getAmount();
          }
          break;
        case PERCENT_OF_AMOUNT_AND_INTEREST:
          amountPercentageAppliedTo = this.loan.getPrincipal().getAmount()
              .add(this.loan.getTotalInterest());
          break;
        case PERCENT_OF_INTEREST:
          amountPercentageAppliedTo = this.loan.getTotalInterest();
          break;
        case PERCENT_OF_DISBURSEMENT_AMOUNT:
          LoanTrancheDisbursementCharge loanTrancheDisbursementCharge = this.loanTrancheDisbursementCharge;
          amountPercentageAppliedTo = loanTrancheDisbursementCharge.getLoanDisbursementDetails()
              .principal();
          break;
        default:
          break;
      }
    }
    update(amount, dueDate, amountPercentageAppliedTo, numberOfRepayments, BigDecimal.ZERO);
  }

  private void updateInstallmentCharges() {
    final Collection<LoanInstallmentCharge> remove = new HashSet<>();
    final List<LoanInstallmentCharge> newChargeInstallments = this.loan.generateInstallmentLoanCharges(
        this);
    if (this.loanInstallmentCharge.isEmpty()) {
      this.loanInstallmentCharge.addAll(newChargeInstallments);
    } else {
      int index = 0;
      final List<LoanInstallmentCharge> oldChargeInstallments = new ArrayList<>();
      if (this.loanInstallmentCharge != null && !this.loanInstallmentCharge.isEmpty()) {
        oldChargeInstallments.addAll(this.loanInstallmentCharge);
      }
      Collections.sort(oldChargeInstallments);
      final LoanInstallmentCharge[] loanChargePerInstallmentArray = newChargeInstallments
          .toArray(new LoanInstallmentCharge[newChargeInstallments.size()]);
      for (final LoanInstallmentCharge chargePerInstallment : oldChargeInstallments) {
        if (index == loanChargePerInstallmentArray.length) {
          remove.add(chargePerInstallment);
          chargePerInstallment.getInstallment().getInstallmentCharges()
              .remove(chargePerInstallment);
        } else {
          LoanInstallmentCharge newLoanInstallmentCharge = loanChargePerInstallmentArray[index++];
          newLoanInstallmentCharge.getInstallment().getInstallmentCharges()
              .remove(newLoanInstallmentCharge);
          chargePerInstallment.copyFrom(newLoanInstallmentCharge);
        }
      }
      this.loanInstallmentCharge.removeAll(remove);
      while (index < loanChargePerInstallmentArray.length) {
        this.loanInstallmentCharge.add(loanChargePerInstallmentArray[index++]);
      }
    }
    Money amount = Money.zero(this.loan.getCurrency());
    for (LoanInstallmentCharge charge : this.loanInstallmentCharge) {
      amount = amount.plus(charge.getAmount());
    }
    this.amount = amount.getAmount();
  }

  public boolean isDueAtDisbursement() {
    return this.chargeTime.equals(ChargeTimeType.DISBURSEMENT)
        || this.chargeTime.equals(ChargeTimeType.TRANCHE_DISBURSEMENT);
  }

  public boolean isSpecifiedDueDate() {
    return this.chargeTime.equals(ChargeTimeType.SPECIFIED_DUE_DATE);
  }

  public boolean isInstalmentFee() {
    return this.chargeTime.equals(ChargeTimeType.INSTALMENT_FEE);
  }

  public boolean isOverdueInstallmentCharge() {
    return this.chargeTime.equals(ChargeTimeType.OVERDUE_INSTALLMENT);
  }

  public LoanChargeCommand toCommand() {
    return new LoanChargeCommand(getId(), this.charge.getId(), this.amount, this.chargeTime,
        this.chargeCalculation, getDueLocalDate());
  }

  public LocalDate getDueLocalDate() {
    return this.dueDate;
  }

  private boolean determineIfFullyPaid() {
    if (this.amount == null) {
      return true;
    }
    return BigDecimal.ZERO.compareTo(calculateOutstanding()) == 0;
  }

  private BigDecimal calculateOutstanding() {
    if (this.amount == null) {
      return null;
    }
    BigDecimal amountPaidLocal = BigDecimal.ZERO;
    if (this.amountPaid != null) {
      amountPaidLocal = this.amountPaid;
    }

    BigDecimal amountWaivedLocal = BigDecimal.ZERO;
    if (this.amountWaived != null) {
      amountWaivedLocal = this.amountWaived;
    }

    BigDecimal amountWrittenOffLocal = BigDecimal.ZERO;
    if (this.amountWrittenOff != null) {
      amountWrittenOffLocal = this.amountWrittenOff;
    }

    final BigDecimal totalAccountedFor = amountPaidLocal.add(amountWaivedLocal)
        .add(amountWrittenOffLocal);

    return this.amount.subtract(totalAccountedFor);
  }

  public BigDecimal percentageOf(final BigDecimal value) {
    return percentageOf(value, this.percentage);
  }

  /**
   * @param percentageOf
   * @returns a minimum cap or maximum cap set on charges if the criteria fits else it returns the
   * percentageOf if the amount is within min and max cap
   */
  private BigDecimal minimumAndMaximumCap(final BigDecimal percentageOf) {
    BigDecimal minMaxCap = BigDecimal.ZERO;
    if (this.minCap != null) {
      final int minimumCap = percentageOf.compareTo(this.minCap);
      if (minimumCap == -1) {
        minMaxCap = this.minCap;
        return minMaxCap;
      }
    }
    if (this.maxCap != null) {
      final int maximumCap = percentageOf.compareTo(this.maxCap);
      if (maximumCap == 1) {
        minMaxCap = this.maxCap;
        return minMaxCap;
      }
    }
    minMaxCap = percentageOf;
    // this will round the amount value
    if (this.loan != null && minMaxCap != null) {
      minMaxCap = Money.of(this.loan.getCurrency(), minMaxCap).getAmount();
    }
    return minMaxCap;
  }

  public BigDecimal amount() {
    return this.amount;
  }

  public BigDecimal amountOutstanding() {
    return this.amountOutstanding;
  }

  public Money getAmountOutstanding(final MonetaryCurrency currency) {
    return Money.of(currency, this.amountOutstanding);
  }

  public boolean hasNotLoanIdentifiedBy(final Long loanId) {
    return !hasLoanIdentifiedBy(loanId);
  }

  public boolean hasLoanIdentifiedBy(final Long loanId) {
    return this.loan.hasIdentifyOf(loanId);
  }

  public boolean isDueForCollectionFromAndUpToAndIncluding(final LocalDate fromNotInclusive,
      final LocalDate upToAndInclusive) {
    final LocalDate dueDate = getDueLocalDate();
    return occursOnDayFromAndUpToAndIncluding(fromNotInclusive, upToAndInclusive, dueDate);
  }

  private boolean occursOnDayFromAndUpToAndIncluding(final LocalDate fromNotInclusive,
      final LocalDate upToAndInclusive,
      final LocalDate target) {
    return target != null && target.isAfter(fromNotInclusive) && !target.isAfter(upToAndInclusive);
  }

  public boolean isFeeCharge() {
    return !this.penaltyCharge;
  }

  public boolean isNotFullyPaid() {
    return !isPaid();
  }

  public boolean isChargePending() {
    return isNotFullyPaid() && !isWaived();
  }

  public boolean isPaidOrPartiallyPaid(final MonetaryCurrency currency) {

    final Money amountWaivedOrWrittenOff = getAmountWaived(currency).plus(
        getAmountWrittenOff(currency));
    return Money.of(currency, this.amountPaid).plus(amountWaivedOrWrittenOff).isGreaterThanZero();
  }

  public Money getAmount(final MonetaryCurrency currency) {
    return Money.of(currency, this.amount);
  }

  public Money getAmountPaid(final MonetaryCurrency currency) {
    return Money.of(currency, this.amountPaid);
  }

  public Money getAmountWaived(final MonetaryCurrency currency) {
    return Money.of(currency, this.amountWaived);
  }

  public Money getAmountWrittenOff(final MonetaryCurrency currency) {
    return Money.of(currency, this.amountWrittenOff);
  }

  /**
   * @param incrementBy
   * @param installmentNumber
   * @param feeAmount         TODO
   * @return Actual amount paid on this charge
   */
  public Money updatePaidAmountBy(final Money incrementBy, final Integer installmentNumber,
      final Money feeAmount) {
    Money processAmount = Money.zero(incrementBy.getCurrency());
    if (isInstalmentFee()) {
      if (installmentNumber == null) {
        processAmount = getUnpaidInstallmentLoanCharge().updatePaidAmountBy(incrementBy, feeAmount);
      } else {
        processAmount = getInstallmentLoanCharge(installmentNumber).updatePaidAmountBy(incrementBy,
            feeAmount);
      }
    } else {
      processAmount = incrementBy;
    }
    Money amountPaidToDate = Money.of(processAmount.getCurrency(), this.amountPaid);
    final Money amountOutstanding = Money.of(processAmount.getCurrency(), this.amountOutstanding);

    Money amountPaidOnThisCharge = Money.zero(processAmount.getCurrency());
    if (processAmount.isGreaterThanOrEqualTo(amountOutstanding)) {
      amountPaidOnThisCharge = amountOutstanding;
      amountPaidToDate = amountPaidToDate.plus(amountOutstanding);
      this.amountPaid = amountPaidToDate.getAmount();
      this.amountOutstanding = BigDecimal.ZERO;
      Money waivedAmount = getAmountWaived(processAmount.getCurrency());
      if (waivedAmount.isGreaterThanZero()) {
        this.waived = true;
      } else {
        this.paid = true;
      }

    } else {
      amountPaidOnThisCharge = processAmount;
      amountPaidToDate = amountPaidToDate.plus(processAmount);
      this.amountPaid = amountPaidToDate.getAmount();
      this.amountOutstanding = calculateAmountOutstanding(incrementBy.getCurrency());
    }
    return amountPaidOnThisCharge;
  }

  public String name() {
    return this.charge.getName();
  }

  public String currencyCode() {
    return this.charge.getCurrencyCode();
  }

  /*
   * @Override public boolean equals(final Object obj) { if (obj == null) { return false; } if (obj == this) { return
   * true; } if (obj.getClass() != getClass()) { return false; } final LoanCharge rhs = (LoanCharge) obj; return new
   * EqualsBuilder().appendSuper(super.equals(obj)) // .append(getId(), rhs.getId()) // .append(this.charge.getId(),
   * rhs.charge.getId()) // .append(this.amount, rhs.amount) // .append(getDueLocalDate(), rhs.getDueLocalDate()) //
   * .isEquals(); }
   *
   * @Override public int hashCode() { return 1;
   *
   * return new HashCodeBuilder(3, 5) // .append(getId()) // .append(this.charge.getId()) //
   * .append(this.amount).append(getDueLocalDate()) // .toHashCode();
   *
   * }
   */

  public void updateAmount(final BigDecimal amount) {
    this.amount = amount;
    calculateOutstanding();
  }

  public LoanInstallmentCharge getUnpaidInstallmentLoanCharge() {
    LoanInstallmentCharge unpaidChargePerInstallment = null;
    for (final LoanInstallmentCharge loanChargePerInstallment : this.loanInstallmentCharge) {
      if (loanChargePerInstallment.isPending() && (unpaidChargePerInstallment == null
          || unpaidChargePerInstallment
          .getRepaymentInstallment().getDueDate()
          .isAfter(loanChargePerInstallment.getRepaymentInstallment().getDueDate()))) {
        unpaidChargePerInstallment = loanChargePerInstallment;
      }
    }
    return unpaidChargePerInstallment;
  }

  public LoanInstallmentCharge getInstallmentLoanCharge(final LocalDate periodDueDate) {
    for (final LoanInstallmentCharge loanChargePerInstallment : this.loanInstallmentCharge) {
      if (periodDueDate.isEqual(loanChargePerInstallment.getRepaymentInstallment().getDueDate())) {
        return loanChargePerInstallment;
      }
    }
    return null;
  }

  public LoanInstallmentCharge getInstallmentLoanCharge(final Integer installmentNumber) {
    for (final LoanInstallmentCharge loanChargePerInstallment : this.loanInstallmentCharge) {
      if (installmentNumber.equals(
          loanChargePerInstallment.getRepaymentInstallment().getInstallmentNumber().intValue())) {
        return loanChargePerInstallment;
      }
    }
    return null;
  }

  public void setInstallmentLoanCharge(final LoanInstallmentCharge loanInstallmentCharge,
      final Integer installmentNumber) {
    LoanInstallmentCharge loanInstallmentChargeToBeRemoved = null;
    for (final LoanInstallmentCharge loanChargePerInstallment : this.loanInstallmentCharge) {
      if (installmentNumber.equals(
          loanChargePerInstallment.getRepaymentInstallment().getInstallmentNumber().intValue())) {
        loanInstallmentChargeToBeRemoved = loanChargePerInstallment;
        break;
      }
    }
    this.loanInstallmentCharge.remove(loanInstallmentChargeToBeRemoved);
    this.loanInstallmentCharge.add(loanInstallmentCharge);
  }

  public void clearLoanInstallmentCharges() {
    this.loanInstallmentCharge.clear();
  }

  public void addLoanInstallmentCharges(
      final Collection<LoanInstallmentCharge> installmentCharges) {
    this.loanInstallmentCharge.addAll(installmentCharges);
  }

  public boolean hasNoLoanInstallmentCharges() {
    return this.loanInstallmentCharge.isEmpty();
  }

  public Set<LoanInstallmentCharge> installmentCharges() {
    return this.loanInstallmentCharge;
  }

  public List<LoanChargePaidDetail> fetchRepaymentInstallment(final MonetaryCurrency currency) {
    List<LoanChargePaidDetail> chargePaidDetails = new ArrayList<>();
    for (final LoanInstallmentCharge loanChargePerInstallment : this.loanInstallmentCharge) {
      if (!loanChargePerInstallment.isChargeAmountpaid(currency)
          && loanChargePerInstallment.getAmountThroughChargePayment(currency).isGreaterThanZero()) {
        LoanChargePaidDetail chargePaidDetail = new LoanChargePaidDetail(
            loanChargePerInstallment.getAmountThroughChargePayment(currency),
            loanChargePerInstallment.getRepaymentInstallment(), isFeeCharge());
        chargePaidDetails.add(chargePaidDetail);
      }
    }
    return chargePaidDetails;
  }

  public void setActive(boolean active) {
    this.active = active;
    if (!active) {
      this.overdueInstallmentCharge = null;
      this.loanTrancheDisbursementCharge = null;
      this.clearLoanInstallmentCharges();
    }
  }

  public BigDecimal amountOrPercentage() {
    return this.amountOrPercentage;
  }

  public BigDecimal chargeAmount() {
    BigDecimal totalChargeAmount = this.amountOutstanding;
    if (this.amountPaid != null) {
      totalChargeAmount = totalChargeAmount.add(this.amountPaid);
    }
    if (this.amountWaived != null) {
      totalChargeAmount = totalChargeAmount.add(this.amountWaived);
    }
    if (this.amountWrittenOff != null) {
      totalChargeAmount = totalChargeAmount.add(this.amountWrittenOff);
    }
    return totalChargeAmount;
  }

  public void updateOverdueInstallmentCharge(
      LoanOverdueInstallmentCharge overdueInstallmentCharge) {
    this.overdueInstallmentCharge = overdueInstallmentCharge;
  }

  public void updateLoanTrancheDisbursementCharge(
      final LoanTrancheDisbursementCharge loanTrancheDisbursementCharge) {
    this.loanTrancheDisbursementCharge = loanTrancheDisbursementCharge;
  }

  public void updateWaivedAmount(MonetaryCurrency currency) {
    if (isInstalmentFee()) {
      this.amountWaived = BigDecimal.ZERO;
      for (final LoanInstallmentCharge chargePerInstallment : this.loanInstallmentCharge) {
        final Money amountWaived = chargePerInstallment.updateWaivedAndAmountPaidThroughChargePaymentAmount(
            currency);
        this.amountWaived = this.amountWaived.add(amountWaived.getAmount());
        this.amountOutstanding = this.amountOutstanding.subtract(amountWaived.getAmount());
        if (determineIfFullyPaid() && Money.of(currency, this.amountWaived).isGreaterThanZero()) {
          this.paid = false;
          this.waived = true;
        }
      }
      return;
    }

    Money waivedAmount = Money.of(currency, this.amountWaived);
    if (waivedAmount.isGreaterThanZero()) {
      if (waivedAmount.isGreaterThan(this.getAmount(currency))) {
        this.amountWaived = this.getAmount(currency).getAmount();
        this.amountOutstanding = BigDecimal.ZERO;
        this.paid = false;
        this.waived = true;
      } else if (waivedAmount.isLessThan(this.getAmount(currency))) {
        this.paid = false;
        this.waived = false;
      }
    }

  }

  public LoanTrancheDisbursementCharge getTrancheDisbursementCharge() {
    return this.loanTrancheDisbursementCharge;
  }

  public Money undoPaidOrPartiallyAmountBy(final Money incrementBy, final Integer installmentNumber,
      final Money feeAmount) {
    Money processAmount = Money.zero(incrementBy.getCurrency());
    if (isInstalmentFee()) {
      if (installmentNumber == null) {
        processAmount = getLastPaidOrPartiallyPaidInstallmentLoanCharge(
            incrementBy.getCurrency()).undoPaidAmountBy(incrementBy,
            feeAmount);
      } else {
        processAmount = getInstallmentLoanCharge(installmentNumber).undoPaidAmountBy(incrementBy,
            feeAmount);
      }
    } else {
      processAmount = incrementBy;
    }
    Money amountPaidToDate = Money.of(processAmount.getCurrency(), this.amountPaid);

    Money amountDeductedOnThisCharge = Money.zero(processAmount.getCurrency());
    if (processAmount.isGreaterThanOrEqualTo(amountPaidToDate)) {
      amountDeductedOnThisCharge = amountPaidToDate;
      amountPaidToDate = Money.zero(processAmount.getCurrency());
      this.amountPaid = amountPaidToDate.getAmount();
      this.amountOutstanding = this.amount;
      this.paid = false;

    } else {
      amountDeductedOnThisCharge = processAmount;
      amountPaidToDate = amountPaidToDate.minus(processAmount);
      this.amountPaid = amountPaidToDate.getAmount();
      this.amountOutstanding = calculateAmountOutstanding(incrementBy.getCurrency());
    }
    return amountDeductedOnThisCharge;
  }

  public LoanInstallmentCharge getLastPaidOrPartiallyPaidInstallmentLoanCharge(
      MonetaryCurrency currency) {
    LoanInstallmentCharge paidChargePerInstallment = null;
    for (final LoanInstallmentCharge loanChargePerInstallment : this.loanInstallmentCharge) {
      Money outstanding = Money.of(currency, loanChargePerInstallment.getAmountOutstanding());
      final boolean partiallyPaid = outstanding.isGreaterThanZero()
          && outstanding.isLessThan(loanChargePerInstallment.getAmount(currency));
      if ((partiallyPaid || loanChargePerInstallment.isPaid()) && (paidChargePerInstallment == null
          || paidChargePerInstallment
          .getRepaymentInstallment().getDueDate()
          .isBefore(loanChargePerInstallment.getRepaymentInstallment().getDueDate()))) {
        paidChargePerInstallment = loanChargePerInstallment;
      }
    }
    return paidChargePerInstallment;
  }

  public boolean isDisbursementCharge() {
    return this.chargeTime.equals(ChargeTimeType.DISBURSEMENT);
  }

  public boolean isTrancheDisbursementCharge() {
    return this.chargeTime.equals(ChargeTimeType.TRANCHE_DISBURSEMENT);
  }

  public boolean isDueDateCharge() {
    return this.dueDate != null;
  }

  public void undoWaived() {
    this.waived = false;
  }

}
