package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.accounting.enums.AccountType;
import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.TransactionProcessingStrategy;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "PostLoansRequest")
public class PostLoansRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 9031983025575413549L;

  @NotNull
  @Min(1)
  @Schema(example = "1")
  private Long customerId;
  @NotNull
  @Min(1)
  @Schema(example = "1")
  private Long productId;
  private Long calendarId;
  private String accountNo;
  @NotNull
  @DecimalMin(value = "0", inclusive = false)
  @Schema(example = "100,000.00")
  private BigDecimal principal;
  @NotNull
  @Min(1)
  @Schema(example = "12")
  private Integer loanTermFrequency;
  @NotNull
  @Schema(example = "MONTHS")
  private PeriodFrequencyType loanTermFrequencyType;
  @NotNull
  @Min(1)
  @Schema(example = "12")
  private Integer numberOfRepayments;
  @NotNull
  @Min(1)
  @Schema(example = "1")
  private Integer repaymentEvery;
  @NotNull
  @Schema(example = "MONTHS")
  private PeriodFrequencyType repaymentFrequencyType;
  @NotNull
  @DecimalMin(value = "0")
  @Schema(example = "2")
  private BigDecimal interestRatePerPeriod;
  private BigDecimal interestRateDifferential;
  @NotNull
  @Schema(example = "EQUAL_PRINCIPAL")
  private AmortizationType amortizationType;
  @DecimalMin(value = "0")
  @DecimalMax(value = "100")
  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  @NotNull
  @Schema(example = "FLAT")
  private InterestType interestType;
  @NotNull
  @Schema(example = "SAME_AS_REPAYMENT_PERIOD")
  private InterestCalculationPeriodType interestCalculationPeriodType;
  @NotNull
  @Schema(example = "2024-01-01")
  private LocalDate expectedDisbursementDate;
  @Schema(example = "2024-01-01")
  private LocalDate repaymentsStartingFromDate;
  private Integer graceOnPrincipalPayment;
  private Integer graceOnInterestPayment;
  private Integer graceOnInterestCharged;
  private Integer graceOnArrearsAgeing;
  private BigDecimal inArrearsTolerance;
  private BigDecimal fixedEmiAmount;
  private BigDecimal maxOutstandingLoanBalance;
  private Integer recurringMoratoriumOnPrincipalPeriods;
  private LocalDate interestChargedFromDate;
  @NotNull
  @Schema(example = "PENALTIES_FEES_INTEREST_PRINCIPAL")
  private TransactionProcessingStrategy transactionProcessingStrategy;
  @Schema(example = "DAYS_360")
  private DaysInYearType daysInYearType;
  @NotNull
  @Schema(example = "INDIVIDUAL")
  private AccountType loanType;
  @NotNull
  @Schema(example = "2024-01-01")
  private LocalDate submittedOnDate;
  @Size(max = 100)
  @Schema(example = "7864448671727")
  private String externalId;
  @Schema(example = "ONE")
  private NthDayType repaymentFrequencyNthDayType;
  @Schema(example = "MONDAY")
  private DayOfWeekType repaymentFrequencyDayOfWeekType;
  @Size(max = 500)
  private String submittedOnNote;
  @Min(1)
  private Long fundId;
  @Min(1)
  private Long loanOfficerId;
  @Min(1)
  private Long loanPurposeId;
  @Min(1)
  private Long loanCollateralId;
  @Min(1)
  private Long linkAccountId;
  private List<Long> charges;
  private List<Long> rates;
  private Boolean syncDisbursementWithMeeting;
  private Boolean createStandingInstructionAtDisbursement;
  private Boolean allowPartialPeriodInterestCalculation;
  private Boolean isFloatingInterestRate;
  private List<PostLoansDisbursementData> disbursementData;
  private List<PostLoansCollateralData> collateral;

  @Getter
  @Setter
  public static class PostLoansDisbursementData implements Serializable {

    @Serial
    private static final long serialVersionUID = 4961164668353279079L;

    @Schema(example = "[2024, 1, 1]")
    private LocalDate expectedDisbursementDate;
    @Schema(example = "1000.00")
    private BigDecimal principal;
    @Schema(example = "1000.00")
    private BigDecimal netDisbursalAmount;
    private String loanChargeId;
  }

  @Getter
  @Setter
  public static class PostLoansCollateralData implements Serializable {

    @Serial
    private static final long serialVersionUID = 7694783337602830184L;
    @Schema(example = "1")
    private Long id;
    @Schema(example = "1")
    private Long clientCollateralId;
    @Schema(example = "1000.00")
    private BigDecimal quantity;
  }

}
