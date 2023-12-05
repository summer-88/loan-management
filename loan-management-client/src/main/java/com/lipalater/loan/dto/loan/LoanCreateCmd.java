package com.lipalater.loan.dto.loan;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class LoanCreateCmd {

  private String loanType;
  private Integer productId;
  private Integer clientId;
  private BigDecimal principal;
  private Integer loanTermFrequency;
  private String loanTermFrequencyType;
  private Integer numberOfRepayments;
  private Integer repaymentEvery;
  private String repaymentFrequencyType;
  private Integer interestType;
  private String interestCalculationPeriodType;
  private BigDecimal interestRatePerPeriod;
  private Integer amortizationType;
  private Integer transactionProcessingStrategyId;
  private LocalDate expectedDisbursementDate;
  private LocalDate submittedOnDate;
  private String submittedOnNote;
  private String repaymentsStartingFromDate;
  private Integer graceOnPrincipalPayment;
  private Integer graceOnInterestPayment;
  private Integer graceOnInterestCharged;
  private Integer fundId;
  private Integer loanOfficerId;
  private Integer loanPurposeId;
  private Integer linkAccountId;
  private List<ChargesDTO> charges;
  private String externalId;

  @NoArgsConstructor
  @Data
  public static class ChargesDTO {

    private Integer chargeId;
    private Double amount;
    private Integer chargeTimeType;
    private Integer chargeCalculationType;
    private String dueDate;
  }
}
