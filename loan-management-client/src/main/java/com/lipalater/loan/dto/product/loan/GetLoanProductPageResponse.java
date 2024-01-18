package com.lipalater.loan.dto.product.loan;


import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.TransactionProcessingStrategy;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "GetLoanProductPageResponse")
public class GetLoanProductPageResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = 530313438611030516L;

  @NotNull
  private Long id;

  @NotBlank
  private String name;

  @NotBlank
  private String shortName;

  @NotBlank
  private String description;

  @Min(0)
  @NotNull
  @Schema(example = "5000.00")
  private BigDecimal minPrincipal;

  @Min(0)
  @NotNull
  @Schema(example = "10000.00")
  private BigDecimal principal;

  @Min(0)
  @NotNull
  @Schema(example = "15000.00")
  private BigDecimal maxPrincipal;

  @Min(1)
  @NotNull
  @Schema(example = "1")
  private Integer minNumberOfRepayments;

  @Min(1)
  @NotNull
  @Schema(example = "1")
  private Integer maxNumberOfRepayments;

  @Min(1)
  @NotNull
  @Schema(example = "12")
  private Integer numberOfRepayments;

  @NotNull
  @Schema(example = "MONTHS")
  private PeriodFrequencyType repaymentFrequencyType;

  @Min(0)
  @NotNull
  @Schema(example = "0")
  private BigDecimal minInterestRatePerPeriod;

  @Min(0)
  @NotNull
  @Schema(example = "1.75")
  private BigDecimal interestRatePerPeriod;

  @Min(0)
  @NotNull
  @Schema(example = "23.4")
  private BigDecimal maxInterestRatePerPeriod;

  @NotNull
  @Schema(example = "MONTHS")
  private PeriodFrequencyType interestRateFrequencyType;

  @Min(1)
  @Schema(example = "30")
  private Integer minimumDaysBetweenDisbursalAndFirstRepayment;

  @Schema(example = "false")
  private boolean canUseForTopUp;

  @NotNull
  private Long productGroupId;

  @NotBlank
  private String productGroup;

  @NotNull
  private AmortizationType amortizationType;

  @NotNull
  private InterestType interestType;

  @NotNull
  private InterestCalculationPeriodType interestCalculationPeriodType;

  @NotNull
  private TransactionProcessingStrategy transactionProcessingStrategy;
}
