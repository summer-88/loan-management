package com.lipalater.loan.dto.product.loan;


import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.charge.ChargeProductDto;
import com.lipalater.loan.dto.product.group.data.ProductGroupData;
import com.lipalater.loan.dto.product.loan.enums.AccountingRuleType;
import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.DaysInMonthType;
import com.lipalater.loan.dto.product.loan.enums.DaysInYearType;
import com.lipalater.loan.dto.product.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.RepaymentStartDateType;
import com.lipalater.loan.dto.product.loan.enums.TransactionProcessingStrategy;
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
  @Schema(example = "personal loan product description")
  private String description;
  @Schema(example = """
      {
      "id": 359,
      "name": "Individual Loan",
      "hierarchy": "359",
      "type": "LOAN"
      }
      """)
  private ProductGroupData productGroup;
  @Schema(example = "1")
  private Long fundId;
  @Schema(example = "fund1")
  private String fundName;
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
  private BigDecimal minInterestRatePerPeriod;
  private BigDecimal maxInterestRatePerPeriod;
  private PeriodFrequencyType interestRateFrequencyType;
  @Schema(example = "15.000000")
  private BigDecimal annualInterestRate;
  private Boolean isLinkedToFloatingInterestRates;
  private Boolean isFloatingInterestRateCalculationAllowed;
  private Boolean allowVariableInstallments;
  private Integer minimumGap;
  private Integer maximumGap;
  private AmortizationType amortizationType;
  private InterestType interestType;
  private InterestCalculationPeriodType interestCalculationPeriodType;
  private Boolean allowPartialPeriodInterestCalculation;
  private Integer inArrearsTolerance;
  @Schema(example = "PENALTIES_FEES_INTEREST_PRINCIPAL")
  private TransactionProcessingStrategy transactionProcessingStrategy;
  private Integer overdueDaysForNPA;
  private DaysInMonthType daysInMonthType;
  private DaysInYearType daysInYearType;
  @Schema(example = "true")
  private Boolean isInterestRecalculationEnabled;
  private Integer minimumDaysBetweenDisbursalAndFirstRepayment;
  private Boolean canDefineInstallmentAmount;
  private Integer installmentAmountInMultiplesOf;
  private Boolean reverseOverdueDaysNPAInterest;
  private Boolean canAutoAllocateOverpayments;
  private Boolean inDuplum;
  private Boolean autoDisburse;
  private List<ChargeProductDto> charges;
  private AccountingRuleType accountingRule;
  private Boolean canUseForTopUp;


  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  private GetLoanProductsInterestRecalculationData interestRecalculationData;

  @Schema(example = "0")
  private Integer principalThresholdForLastInstalment;
  private RepaymentStartDateType repaymentStartDateType;
}
