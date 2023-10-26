package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.loan.enums.*;
import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class Loan implements Entity<Loan,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = -8878026289977890517L;

    private Integer id;

    private LoanType loanType;

    private Integer productId;

    private Integer clientId;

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

    private Integer fundId;

    private Integer officeId;

    private Integer loanOfficerId;

    private Integer loanPurposeId;

    private Integer linkAccountId;

    private String accountNo;

    private String externalId;

    private Boolean allowPartialPeriodInterestCalculation = false;

    private Boolean createStandingInstructionAtDisbursement = false;

    private LoanStatus status;

    private LocalDate disbursementDate;

    private List<Charge> chargeList;

    @Data
    public static class Charge {
        private Integer id;

        private Integer loanId;

        private Integer chargeId;

        private BigDecimal amount;

        private ChargeTimeType chargeTimeType;

        private ChargeCalculationType chargeCalculationType;

        private LocalDate dueDate;
    }

    @Override
    public Integer id() {
        return id;
    }
}
