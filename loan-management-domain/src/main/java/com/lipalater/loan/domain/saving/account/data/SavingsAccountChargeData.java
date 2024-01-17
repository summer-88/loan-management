package com.lipalater.loan.domain.saving.account.data;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import com.lipalater.loan.dto.organization.currency.data.CurrencyData;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.MonthDay;


/**
 * Immutable data object for Savings Account charge data.
 */
@SuppressWarnings("unused")
public class SavingsAccountChargeData implements Serializable {

    private final Long id;

    private final Long chargeId;

    private final Long accountId;

    private final String name;

    private final EnumOptionData chargeTimeType;

    private final LocalDate dueDate;

    private final MonthDay feeOnMonthDay;

    private final Integer feeInterval;

    private final EnumOptionData chargeCalculationType;

    private final BigDecimal percentage;

    private final BigDecimal amountPercentageAppliedTo;

    private final CurrencyData currency;

    private final BigDecimal amount;

    private final BigDecimal amountPaid;

    private final BigDecimal amountWaived;

    private final BigDecimal amountWrittenOff;

    private final BigDecimal amountOutstanding;

    private final BigDecimal amountOrPercentage;

    private final boolean penalty;

    private final Boolean isActive;

    private final Boolean isFreeWithdrawal;

    private final Integer freeWithdrawalChargeFrequency;

    private final Integer restartFrequency;

    private final Integer restartFrequencyEnum;

    private final LocalDate inactivationDate;



    public SavingsAccountChargeData(Long chargeId, BigDecimal amount, LocalDate dueDate) {
        this.chargeId = chargeId;
        this.amount = amount;
        this.dueDate = dueDate;
        this.id = null;
        this.accountId = null;
        this.name = null;
        this.chargeTimeType = null;
        this.feeOnMonthDay = null;
        this.feeInterval = null;
        this.chargeCalculationType = null;
        this.percentage = null;
        this.amountPercentageAppliedTo = null;
        this.currency = null;
        this.amountPaid = null;
        this.amountWaived = null;
        this.amountWrittenOff = null;
        this.amountOutstanding = null;
        this.amountOrPercentage = null;
        this.penalty = false;
        this.isActive = null;
        this.inactivationDate = null;
        this.isFreeWithdrawal = null;
        this.freeWithdrawalChargeFrequency = null;
        this.restartFrequency = null;
        this.restartFrequencyEnum = null;
    }

    public SavingsAccountChargeData(Long chargeId, BigDecimal amount, EnumOptionData chargeTimeType, boolean isPenalty) {
        this.chargeId = chargeId;
        this.amount = amount;
        this.dueDate = null;
        this.id = null;
        this.accountId = null;
        this.name = null;
        this.chargeTimeType = chargeTimeType;
        this.feeOnMonthDay = null;
        this.feeInterval = null;
        this.chargeCalculationType = null;
        this.percentage = null;
        this.amountPercentageAppliedTo = null;
        this.currency = null;
        this.amountPaid = null;
        this.amountWaived = null;
        this.amountWrittenOff = null;
        this.amountOutstanding = null;
        this.amountOrPercentage = null;
        this.penalty = isPenalty;
        this.isActive = null;
        this.inactivationDate = null;
        this.isFreeWithdrawal = null;
        this.freeWithdrawalChargeFrequency = null;
        this.restartFrequency = null;
        this.restartFrequencyEnum = null;
    }


    public static SavingsAccountChargeData instance(final Long id, final Long chargeId, final Long accountId, final String name,
            final CurrencyData currency, final BigDecimal amount, final BigDecimal amountPaid, final BigDecimal amountWaived,
            final BigDecimal amountWrittenOff, final BigDecimal amountOutstanding, final EnumOptionData chargeTimeType,
            final LocalDate dueAsOfDate, final EnumOptionData chargeCalculationType, final BigDecimal percentage,
            final BigDecimal amountPercentageAppliedTo, final boolean penalty,
            final MonthDay feeOnMonthDay, final Integer feeInterval, final Boolean isActive, final Boolean isFreeWithdrawal,
            final Integer freeWithdrawalChargeFrequency, final Integer restartFrequency, final Integer restartFrequencyEnum,
            final LocalDate inactivationDate) {

        return new SavingsAccountChargeData(id, chargeId, accountId, name, chargeTimeType, dueAsOfDate, chargeCalculationType, percentage,
                amountPercentageAppliedTo, currency, amount, amountPaid, amountWaived, amountWrittenOff, amountOutstanding,
                penalty, feeOnMonthDay, feeInterval, isActive, isFreeWithdrawal, freeWithdrawalChargeFrequency, restartFrequency,
                restartFrequencyEnum, inactivationDate);
    }

    public boolean isFeeCharge() {
        return !this.penalty;
    }

    private SavingsAccountChargeData(final Long id, final Long chargeId, final Long accountId, final String name,
            final EnumOptionData chargeTimeType, final LocalDate dueAsOfDate, final EnumOptionData chargeCalculationType,
            final BigDecimal percentage, final BigDecimal amountPercentageAppliedTo, final CurrencyData currency, final BigDecimal amount,
            final BigDecimal amountPaid, final BigDecimal amountWaived, final BigDecimal amountWrittenOff,
            final BigDecimal amountOutstanding,  final boolean penalty,
            final MonthDay feeOnMonthDay, final Integer feeInterval, final Boolean isActive, final Boolean isFreeWithdrawal,
            final Integer freeWithdrawalChargeFrequency, final Integer restartFrequency, final Integer restartFrequencyEnum,
            final LocalDate inactivationDate) {
        this.id = id;
        this.chargeId = chargeId;
        this.accountId = accountId;
        this.name = name;
        this.chargeTimeType = chargeTimeType;
        this.dueDate = dueAsOfDate;
        this.chargeCalculationType = chargeCalculationType;
        this.percentage = percentage;
        this.amountPercentageAppliedTo = amountPercentageAppliedTo;
        this.currency = currency;
        this.amount = amount;
        this.amountPaid = amountPaid;
        this.amountWaived = amountWaived;
        this.amountWrittenOff = amountWrittenOff;
        this.amountOutstanding = amountOutstanding;
        this.amountOrPercentage = getAmountOrPercentage();
        this.penalty = penalty;
        this.feeOnMonthDay = feeOnMonthDay;
        this.feeInterval = feeInterval;
        this.isActive = isActive;
        this.inactivationDate = inactivationDate;
        this.isFreeWithdrawal = isFreeWithdrawal;
        this.freeWithdrawalChargeFrequency = freeWithdrawalChargeFrequency;
        this.restartFrequency = restartFrequency;
        this.restartFrequencyEnum = restartFrequencyEnum;
    }

    private BigDecimal getAmountOrPercentage() {
        return (this.chargeCalculationType != null) && (this.chargeCalculationType.getId().intValue() > 1) ? this.percentage : this.amount;
    }

    public boolean isWithdrawalFee() {
        return ChargeTimeType.fromInt(this.chargeTimeType.getId().intValue()).isWithdrawalFee();
    }

    public boolean isAnnualFee() {
        return ChargeTimeType.fromInt(this.chargeTimeType.getId().intValue()).isAnnualFee();
    }

    public boolean isSavingsActivation() {
        return ChargeTimeType.fromInt(this.chargeTimeType.getId().intValue()).isSavingsActivation();
    }

    public BigDecimal getAmountOutstanding() {
        return this.amountOutstanding;
    }

    public long getAccountId() {
        return this.accountId;
    }

    public boolean isPenaltyCharge() {
        return this.penalty;
    }

    public Long getId() {
        return this.id;
    }

    public boolean isPenalty() {
        return this.penalty;
    }

}
