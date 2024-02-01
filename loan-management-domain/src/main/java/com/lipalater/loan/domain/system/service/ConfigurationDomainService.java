package com.lipalater.loan.domain.system.service;

import java.time.LocalDate;

public interface ConfigurationDomainService {

  boolean isAmazonS3Enabled();

  boolean isRescheduleFutureRepaymentsEnabled();

  boolean isRescheduleRepaymentsOnHolidaysEnabled();

  boolean allowTransactionsOnHolidayEnabled();

  boolean allowTransactionsOnNonWorkingDayEnabled();

  boolean isConstraintApproachEnabledForDatatables();

  Long retrievePenaltyWaitPeriod();

  boolean isPasswordForcedResetEnable();

  Long retrievePasswordLiveTime();

  Long retrieveGraceOnPenaltyPostingPeriod();

  Long retrieveOpeningBalancesContraAccount();

  boolean isSavingsInterestPostingAtCurrentPeriodEnd();

  Integer retrieveFinancialYearBeginningMonth();

  Integer retrieveMinAllowedClientsInGroup();

  Integer retrieveMaxAllowedClientsInGroup();

  boolean isMeetingMandatoryForJLGLoans();

  int getRoundingMode();

  boolean isBackdatePenaltiesEnabled();

  boolean isOrganisationStartDateEnabled();

  LocalDate retrieveOrganisationStartDate();

  boolean isPaymentTypeApplicableForDisbursementCharge();

  boolean isInterestChargedFromDateSameAsDisbursementDate();

  boolean isSkippingMeetingOnFirstDayOfMonthEnabled();

  boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI();

  boolean isPrincipalCompoundingDisabledForOverdueLoans();

  Long retrievePeriodInNumberOfDaysForSkipMeetingDate();

  boolean isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled();

  boolean isDailyTPTLimitEnabled();

  Long getDailyTPTLimit();

  boolean isSMSOTPDeliveryEnabled();

  boolean isEmailOTPDeliveryEnabled();

  Integer retrieveOTPCharacterLength();

  Integer retrieveOTPLiveTime();

  boolean isSubRatesEnabled();

  boolean isFirstRepaymentDateAfterRescheduleAllowedOnHoliday();

  String getAccountMappingForPaymentType();

  String getAccountMappingForCharge();

  boolean isNextDayFixedDepositInterestTransferEnabledForPeriodEnd();

  boolean retrievePivotDateConfig();

  boolean isRelaxingDaysConfigForPivotDateEnabled();

  Long retrieveRelaxingDaysConfigForPivotDate();

  boolean isBusinessDateEnabled();

  boolean isCOBDateAdjustmentEnabled();

  boolean isReversalTransactionAllowed();
}
