package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.loan.product.enums.AccountingRuleType;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInMonthType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.RepaymentStartDateType;
import com.lipalater.loan.dto.loan.product.enums.TransactionProcessingStrategy;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "GetLoanProductsResponse")
public class GetLoanProductsResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = -1369603544162764918L;

  @Schema(example = "1")
  private Long id;
  @Schema(example = "personal loan product")
  private String name;
  @Schema(example = "pe1")
  private String shortName;
  @Schema(example = "false")
  private Boolean includeInBorrowerCycle;
  @Schema(example = "false")
  private Boolean useBorrowerCycle;
  @Schema(example = "[2013, 9, 2]")
  private LocalDate startDate;
  @Schema(example = "[2014, 2, 7]")
  private LocalDate endDate;
  @Schema(example = "loanProduct.active")
  private String status;
  private CurrencyDto currency;
  @Schema(example = "10000.000000")
  private BigDecimal principal;
  @Schema(example = "5000.000000")
  private BigDecimal minPrincipal;
  @Schema(example = "15000.000000")
  private BigDecimal maxPrincipal;
  @Schema(example = "10")
  private Integer numberOfRepayments;
  @Schema(example = "5")
  private Integer minNumberOfRepayments;
  @Schema(example = "15")
  private Integer maxNumberOfRepayments;
  @Schema(example = "7")
  private Integer repaymentEvery;
  private PeriodFrequencyType repaymentFrequencyType;
  @Schema(example = "15.000000")
  private BigDecimal interestRatePerPeriod;
  private PeriodFrequencyType interestRateFrequencyType;
  @Schema(example = "15.000000")
  private BigDecimal annualInterestRate;
  private AmortizationType amortizationType;
  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  private InterestType interestType;
  private InterestCalculationPeriodType interestCalculationPeriodType;
  @Schema(example = "PENALTIES_FEES_INTEREST_PRINCIPAL")
  private TransactionProcessingStrategy transactionProcessingStrategy;
  @Schema(example = "[]")
  private List<Integer> principalVariationsForBorrowerCycle;
  @Schema(example = "[]")
  private List<Integer> interestRateVariationsForBorrowerCycle;
  @Schema(example = "[]")
  private List<Integer> numberOfRepaymentVariationsForBorrowerCycle;
  private DaysInMonthType daysInMonthType;
  private DaysInYearType daysInYearType;
  @Schema(example = "true")
  private Boolean isInterestRecalculationEnabled;
  private GetLoanProductsInterestRecalculationData interestRecalculationData;
  private AccountingRuleType accountingRule;
  @Schema(example = "0")
  private Integer principalThresholdForLastInstalment;
  private RepaymentStartDateType repaymentStartDateType;
}
