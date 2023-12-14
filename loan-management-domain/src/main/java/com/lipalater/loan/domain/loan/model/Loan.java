package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.enums.FrequencyDayOfWeekType;
import com.lipalater.loan.domain.loan.enums.FrequencyNthDayType;
import com.lipalater.loan.domain.loan.enums.LoanStatus;
import com.lipalater.loan.domain.loan.enums.LoanType;
import com.lipalater.loan.domain.loan.enums.TransactionProcessingStrategyId;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.FrequencyType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Loan extends AuditableModel implements Entity<Loan, Long> {

  @Serial
  private static final long serialVersionUID = -8878026289977890517L;

  private String accountNo;

  private LoanStatus status;

  private Integer clientId;

  private LoanType loanType;

  private Integer loanProductId;

  private Integer fundId;

  private Integer groupId;

  private Integer calendarId;

  private Boolean syncDisbursementWithMeeting;

  private BigDecimal principal;

  private Integer loanTermFrequency;

  private FrequencyType loanTermFrequencyType;

  private Integer numberOfRepayments;

  private Integer repaymentEvery;

  private FrequencyType repaymentFrequencyType;

  private FrequencyNthDayType repaymentFrequencyNthDayType;

  private FrequencyDayOfWeekType repaymentFrequencyDayOfWeekType;

  private InterestType interestType;

  private InterestCalculationPeriodType interestCalculationPeriodType;

  private AmortizationType amortizationType;

  private TransactionProcessingStrategyId transactionProcessingStrategyId;

  private LocalDate expectedDisbursementDate;

  private LocalDate submittedOnDate;

  private String submittedOnNote;

  private LocalDate repaymentsStartingFromDate;

  private Integer graceOnPrincipalPayment;

  private Integer graceOnInterestPayment;

  private Integer graceOnInterestCharged;

  private Integer officeId;

  private Integer loanOfficerId;

  private Integer loanPurposeId;

  private Integer linkAccountId;

  private String externalId;

  private Boolean allowPartialPeriodInterestCalculation = false;

  private Boolean createStandingInstructionAtDisbursement = false;

  private LocalDate disbursementDate;

  @Override
  public Long id() {
    return getId();
  }
}
