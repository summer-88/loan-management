package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.LoanType;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.TransactionProcessingStrategy;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "PostLoansRequest")
public class PostLoansRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 9031983025575413549L;
  
  @Schema(requiredMode= RequiredMode.REQUIRED, example = "1")
  private Long clientId;
  @Schema(requiredMode= RequiredMode.REQUIRED, example = "1")
  private Long productId;
  @Schema(example = "100,000.00")
  private BigDecimal principal;
  @Schema(example = "12")
  private Integer loanTermFrequency;
  @Schema(example = "MONTHS")
  private PeriodFrequencyType loanTermFrequencyType;
  @Schema(example = "12")
  private Integer numberOfRepayments;
  @Schema(example = "1")
  private Integer repaymentEvery;
  @Schema(example = "MONTHS")
  private PeriodFrequencyType repaymentFrequencyType;
  @Schema(example = "2")
  private BigDecimal interestRatePerPeriod;
  @Schema(example = "EQUAL_PRINCIPAL")
  private AmortizationType amortizationType;
  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  @Schema(example = "FLAT")
  private InterestType interestType;
  @Schema(example = "SAME_AS_REPAYMENT_PERIOD")
  private InterestCalculationPeriodType interestCalculationPeriodType;
  @Schema(example = "2024-01-01")
  private LocalDate expectedDisbursementDate;
  @Schema(example = "PENALTIES_FEES_INTEREST_PRINCIPAL")
  private TransactionProcessingStrategy transactionProcessingStrategy;
  @Schema(example = "DAYS_360", allowableValues = "ACTUAL, DAYS_360, DAYS_364, DAYS_365")
  private DaysInYearType daysInYearType;
  @Schema(example = "INDIVIDUAL")
  private LoanType loanType;
  @Schema(example = "2024-01-01")
  private LocalDate submittedOnDate;
  @Schema(example = "7864448671727")
  private String externalId;
}
