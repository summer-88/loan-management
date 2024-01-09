package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.ConfigurationDomainService;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfigurationDomainServiceImpl implements ConfigurationDomainService {

  public static final String ENABLE_BUSINESS_DATE = "enable_business_date";
  public static final String ENABLE_AUTOMATIC_COB_DATE_ADJUSTMENT = "enable_automatic_cob_date_adjustment";
  private final ConfigurationRepository globalConfigurationRepository;

  @Override
  public boolean isAmazonS3Enabled() {
    return getGlobalConfigurationPropertyData("amazon-S3").getEnabled();
  }

  @Override
  public boolean isRescheduleFutureRepaymentsEnabled() {
    final String rescheduleRepaymentsConfigurationProperty = "reschedule-future-repayments";
    final Configuration property = getGlobalConfigurationPropertyData(
        rescheduleRepaymentsConfigurationProperty);
    return property.getEnabled();
  }

  /*
   * (non-Javadoc)
   *
   * @see org.apache.fineract.infrastructure.configuration.domain. ConfigurationDomainService#isHolidaysEnabled()
   */
  @Override
  public boolean isRescheduleRepaymentsOnHolidaysEnabled() {
    final String holidaysConfigurationProperty = "reschedule-repayments-on-holidays";
    final Configuration property = getGlobalConfigurationPropertyData(
        holidaysConfigurationProperty);
    return property.getEnabled();
  }

  @Override
  public boolean allowTransactionsOnHolidayEnabled() {
    final String allowTransactionsOnHolidayProperty = "allow-transactions-on-holiday";
    final Configuration property = getGlobalConfigurationPropertyData(
        allowTransactionsOnHolidayProperty);
    return property.getEnabled();
  }

  @Override
  public boolean allowTransactionsOnNonWorkingDayEnabled() {
    final String propertyName = "allow-transactions-on-non_workingday";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isConstraintApproachEnabledForDatatables() {
    final String propertyName = "constraint_approach_for_datatables";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public Long retrievePenaltyWaitPeriod() {
    final String propertyName = "penalty-wait-period";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getValue();
  }

  @Override
  public Long retrieveGraceOnPenaltyPostingPeriod() {
    final String propertyName = "grace-on-penalty-posting";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getValue();
  }

  @Override
  public boolean isPasswordForcedResetEnable() {
    final String propertyName = "force-password-reset-days";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public Long retrievePasswordLiveTime() {
    final String propertyName = "force-password-reset-days";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getValue();
  }

  @Override
  public Long retrieveOpeningBalancesContraAccount() {
    final String propertyName = "office-opening-balances-contra-account";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getValue();
  }

  @Override
  public boolean isSavingsInterestPostingAtCurrentPeriodEnd() {
    final String propertyName = "savings-interest-posting-current-period-end";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public Integer retrieveFinancialYearBeginningMonth() {
    final String propertyName = "financial-year-beginning-month";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (Boolean.TRUE.equals(property.getEnabled())) {
      return property.getValue().intValue();
    }
    return 1;
  }

  @Override
  public Integer retrieveMinAllowedClientsInGroup() {
    final String propertyName = "min-clients-in-group";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (Boolean.TRUE.equals(property.getEnabled())) {
      return property.getValue().intValue();
    }
    return null;
  }

  @Override
  public Integer retrieveMaxAllowedClientsInGroup() {
    final String propertyName = "max-clients-in-group";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (Boolean.TRUE.equals(property.getEnabled())) {
      return property.getValue().intValue();
    }
    return null;
  }

  @Override
  public boolean isMeetingMandatoryForJLGLoans() {
    final String propertyName = "meetings-mandatory-for-jlg-loans";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public int getRoundingMode() {
    final String propertyName = "rounding-mode";
    int defaultValue = 6; // 6 Stands for HALF-EVEN
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (Boolean.TRUE.equals(property.getEnabled())) {
      int value = property.getValue().intValue();
      if (value < 0 || value > 6) {
        return defaultValue;
      }
      return value;
    }
    return defaultValue;
  }

  @Override
  public boolean isBackdatePenaltiesEnabled() {
    final String propertyName = "backdate-penalties-enabled";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isOrganisationstartDateEnabled() {
    final String propertyName = "organisation-start-date";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public LocalDate retrieveOrganisationStartDate() {
    final String propertyName = "organisation-start-date";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getDateValue();
  }

  @Override
  public boolean isPaymnetypeApplicableforDisbursementCharge() {
    final String propertyName = "paymenttype-applicable-for-disbursement-charges";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isSkippingMeetingOnFirstDayOfMonthEnabled() {
    return getGlobalConfigurationPropertyData("skip-repayment-on-first-day-of-month").getEnabled();
  }

  @Override
  public boolean isFirstRepaymentDateAfterRescheduleAllowedOnHoliday() {
    return getGlobalConfigurationPropertyData(
        "loan-reschedule-is-first-payday-allowed-on-holiday").getEnabled();
  }

  @Override
  public boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI() {
    return getGlobalConfigurationPropertyData(
        "is-interest-to-be-recovered-first-when-greater-than-emi").getEnabled();
  }

  @Override
  public boolean isPrincipalCompoundingDisabledForOverdueLoans() {
    return getGlobalConfigurationPropertyData(
        "is-principal-compounding-disabled-for-overdue-loans").getEnabled();
  }

  @Override
  public Long retreivePeroidInNumberOfDaysForSkipMeetingDate() {
    final String propertyName = "skip-repayment-on-first-day-of-month";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getValue();

  }

  @Override
  public boolean isInterestChargedFromDateSameAsDisbursementDate() {
    final String propertyName = "interest-charged-from-date-same-as-disbursal-date";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled() {
    final String propertyName = "change-emi-if-repaymentdate-same-as-disbursementdate";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isDailyTPTLimitEnabled() {
    final String propertyName = "daily-tpt-limit";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public Long getDailyTPTLimit() {
    final String propertyName = "daily-tpt-limit";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getValue();
  }

  @Override
  public boolean isSMSOTPDeliveryEnabled() {
    final String propertyName = "use-sms-for-2fa";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isEmailOTPDeliveryEnabled() {
    final String propertyName = "use-email-for-2fa";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public Integer retrieveOTPCharacterLength() {
    final String propertyName = "otp-character-length";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    int defaultValue = 6;
    int value = property.getValue().intValue();
    if (value < 1) {
      return defaultValue;
    }
    return value;
  }

  @Override
  public Integer retrieveOTPLiveTime() {
    final String propertyName = "otp-validity-period";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    int defaultValue = 300;
    int value = property.getValue().intValue();
    if (value < 1) {
      return defaultValue;
    }
    return value;
  }

  @Override
  public boolean retrievePivotDateConfig() {
    final String propertyName = "allow-backdated-transaction-before-interest-posting";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return !property.getEnabled();

  }

  @Override
  public boolean isRelaxingDaysConfigForPivotDateEnabled() {
    final String propertyName = "allow-backdated-transaction-before-interest-posting-date-for-days";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public Long retrieveRelaxingDaysConfigForPivotDate() {
    final String propertyName = "allow-backdated-transaction-before-interest-posting-date-for-days";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (property.getValue() == null) {
      return Long.valueOf(0);
    }
    return property.getValue();
  }

  private Configuration getGlobalConfigurationPropertyData(final String propertyName) {
    Configuration configuration = globalConfigurationRepository.findByNameIgnoreCase(propertyName);
    Assert.isTrue(configuration != null,
        "Configuration property " + propertyName + " does not exist");
    return configuration;
  }

  @Override
  public boolean isSubRatesEnabled() {
    Configuration configuration = getGlobalConfigurationPropertyData("sub-rates");
    if (configuration == null) {
      return false;
    } else {
      return configuration.getEnabled();
    }
  }

  @Override
  public String getAccountMappingForPaymentType() {
    final String propertyName = "account-mapping-for-payment-type";
    String defaultValue = "Asset"; // 1 Stands for Account mapped from asset only
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (Boolean.TRUE.equals(property.getEnabled())) {
      String value = property.getStringValue();
      if (StringUtils.isBlank(value)) {
        return defaultValue;
      }
      return value;
    }
    return defaultValue;
  }

  @Override
  public String getAccountMappingForCharge() {
    final String propertyName = "account-mapping-for-charge";
    String defaultValue = "Income"; // 1 Stands for Account mapped from income only
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    if (Boolean.TRUE.equals(property.getEnabled())) {
      String value = property.getStringValue();
      if (StringUtils.isBlank(value)) {
        return defaultValue;
      }
      return value;
    }
    return defaultValue;
  }

  @Override
  public boolean isNextDayFixedDepositInterestTransferEnabledForPeriodEnd() {
    final String propertyName = "fixed-deposit-transfer-interest-next-day-for-period-end-posting";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }

  @Override
  public boolean isBusinessDateEnabled() {
    return getGlobalConfigurationPropertyData(ENABLE_BUSINESS_DATE).getEnabled();
  }

  @Override
  public boolean isCOBDateAdjustmentEnabled() {
    return getGlobalConfigurationPropertyData(ENABLE_AUTOMATIC_COB_DATE_ADJUSTMENT).getEnabled();
  }

  @Override
  public boolean isReversalTransactionAllowed() {
    final String propertyName = "enable-post-reversal-txns-for-reverse-transactions";
    final Configuration property = getGlobalConfigurationPropertyData(propertyName);
    return property.getEnabled();
  }
}
