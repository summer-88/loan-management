package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.rescheduleloan.model.LoanRescheduleRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LoanRepaymentScheduleHistory extends BaseModel {

  private Loan loan;

  private LoanRescheduleRequest loanRescheduleRequest;

  private Integer installmentNumber;

  private LocalDate fromDate;

  private LocalDate dueDate;

  private BigDecimal principal;

  private BigDecimal interestCharged;

  private BigDecimal feeChargesCharged;

  private BigDecimal penaltyCharges;

  private LocalDateTime createdOnDate;

  private Long createdByUser;

  private Long lastModifiedByUser;

  private LocalDateTime lastModifiedOnDate;

  private Integer version;

  /**
   * LoanRepaymentScheduleHistory constructor
   **/
  protected LoanRepaymentScheduleHistory() {
  }

  /**
   * LoanRepaymentScheduleHistory constructor
   **/
  private LoanRepaymentScheduleHistory(final Loan loan,
      final LoanRescheduleRequest loanRescheduleRequest,
      final Integer installmentNumber, final LocalDate fromDate, final LocalDate dueDate,
      final BigDecimal principal,
      final BigDecimal interestCharged, final BigDecimal feeChargesCharged,
      final BigDecimal penaltyCharges,
      final LocalDateTime createdOnDate, final Long createdByUser, final Long lastModifiedByUser,
      final LocalDateTime lastModifiedOnDate, final Integer version) {

    this.loan = loan;
    this.loanRescheduleRequest = loanRescheduleRequest;
    this.installmentNumber = installmentNumber;
    this.fromDate = fromDate;
    this.dueDate = dueDate;
    this.principal = principal;
    this.interestCharged = interestCharged;
    this.feeChargesCharged = feeChargesCharged;
    this.penaltyCharges = penaltyCharges;
    this.createdOnDate = createdOnDate;
    this.createdByUser = createdByUser;
    this.lastModifiedByUser = lastModifiedByUser;
    this.lastModifiedOnDate = lastModifiedOnDate;
    this.version = version;
  }

  /**
   * @return an instance of the LoanRepaymentScheduleHistory class
   **/
  public static LoanRepaymentScheduleHistory instance(final Loan loan,
      final LoanRescheduleRequest loanRescheduleRequest,
      final Integer installmentNumber, final LocalDate fromDate, final LocalDate dueDate,
      final BigDecimal principal,
      final BigDecimal interestCharged, final BigDecimal feeChargesCharged,
      final BigDecimal penaltyCharges,
      final LocalDateTime createdOnDate, final Long createdByUser, final Long lastModifiedByUser,
      final LocalDateTime lastModifiedOnDate, final Integer version) {

    return new LoanRepaymentScheduleHistory(loan, loanRescheduleRequest, installmentNumber,
        fromDate, dueDate, principal,
        interestCharged, feeChargesCharged, penaltyCharges, createdOnDate, createdByUser,
        lastModifiedByUser, lastModifiedOnDate,
        version);

  }

}
