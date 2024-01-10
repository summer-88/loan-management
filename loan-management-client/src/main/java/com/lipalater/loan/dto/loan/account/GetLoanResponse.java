package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.accounting.enums.AccountType;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetLoanResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = -6153686242636916709L;

  @Schema(example = "1")
  private Long id;
  @Schema(example = "000000001")
  private Long accountNo;
  @Schema(example = "ACTIVE")
  private LoanStatus status;
  @Schema(example = "1")
  private Integer clientId;
  @Schema(example = "Kampala first Client")
  private String clientName;
  @Schema(example = "2")
  private Integer clientOfficeId;
  @Schema(example = "1")
  private Integer loanProductId;
  @Schema(example = "Kampala Product (with cash accounting)")
  private String loanProductName;
  @Schema(example = "Typical Kampala loan product with cash accounting enabled for testing.")
  private String loanProductDescription;
  @Schema(example = "22")
  private Integer loanPurposeId;
  @Schema(example = "option.HousingImprovement")
  private String loanPurposeName;
  @Schema(example = "2")
  private Integer loanOfficerId;
  @Schema(example = "LoanOfficer, Kampala")
  private String loanOfficerName;
  @Schema(example = "INDIVIDUAL")
  private AccountType loanType;
  private CurrencyDto currency;
  @Schema(example = "1000000")
  private BigDecimal principal;
  @Schema(example = "1000.000000")
  private BigDecimal approvedPrincipal;
  @Schema(example = "200.000000")
  private BigDecimal netDisbursalAmount;
  @Schema(example = "12")
  private Integer termFrequency;
  @Schema(example = "MONTHS")
  private PeriodFrequencyType termPeriodFrequencyType;
  @Schema(example = "12")
  private Integer numberOfRepayments;
  @Schema(example = "1")
  private Integer repaymentEvery;
  @Schema(example = "MONTHS")
  private PeriodFrequencyType repaymentFrequencyType;
  @Schema(example = "24")
  private Integer interestRatePerPeriod;
  @Schema(example = "MONTHS")
  private PeriodFrequencyType interestRateFrequencyType;
  @Schema(example = "24")
  private Integer annualInterestRate;
  @Schema(example = "EQUAL_INSTALLMENTS")
  private AmortizationType amortizationType;
  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  @Schema(example = "FLAT")
  private InterestType interestType;
  @Schema(example = "SAME_AS_REPAYMENT_PERIOD")
  private InterestCalculationPeriodType interestCalculationPeriodType;
  @Schema(example = "2")
  private Integer transactionProcessingStrategyId;

}
