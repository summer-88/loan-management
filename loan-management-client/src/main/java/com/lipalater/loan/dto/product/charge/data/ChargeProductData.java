package com.lipalater.loan.dto.product.charge.data;

import com.lipalater.loan.dto.accounting.glaccount.data.GLAccountData;
import com.lipalater.loan.dto.loan.paymenttype.data.PaymentTypeData;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.loan.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.tax.data.TaxGroupData;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.MonthDay;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ChargeProductData implements Serializable {

  @Serial
  private static final long serialVersionUID = 9068361099633604795L;

  private final Long id;
  private final String name;
  private final boolean active;
  private final boolean penalty;
  private final boolean enableFreeWithdrawal;
  private final Integer freeWithdrawalChargeFrequency;
  private final Integer restartFrequency;
  private final PeriodFrequencyType restartFrequencyEnum;
  private final boolean enablePaymentType;
  private final PaymentTypeData paymentTypeOptions;
  private final CurrencyDto currency;
  private final BigDecimal amount;
  private final ChargeTimeType chargeTimeType;
  private final ChargeAppliesTo chargeAppliesTo;
  private final ChargeCalculationType chargeCalculationType;
  private final ChargePaymentMode chargePaymentMode;
  private final MonthDay feeOnMonthDay;
  private final Integer feeInterval;
  private final BigDecimal minCap;
  private final BigDecimal maxCap;
  private final PeriodFrequencyType feeFrequency;
  private final GLAccountData incomeOrLiabilityAccount;
  private final TaxGroupData taxGroup;
}
