package com.lipalater.loan.domain.loan.rescheduleloan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanRescheduleRequestToTermVariationMapping;
import com.lipalater.loan.domain.loan.account.model.LoanTermVariations;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class LoanRescheduleRequest extends BaseModel {

  private Loan loan;

  private Integer statusEnum;

  private Integer rescheduleFromInstallment;

  private LocalDate rescheduleFromDate;

  private Boolean recalculateInterest;

  private CodeValue rescheduleReasonCodeValue;

  private String rescheduleReasonComment;

  private LocalDate submittedOnDate;

  private User submittedByUser;

  private LocalDate approvedOnDate;

  private User approvedByUser;

  private LocalDate rejectedOnDate;

  private User rejectedByUser;

  private Set<LoanRescheduleRequestToTermVariationMapping> loanRescheduleRequestToTermVariationMappings = new HashSet<>();

  /**
   * LoanRescheduleRequest constructor
   **/
  protected LoanRescheduleRequest() {
  }

  /**
   * LoanRescheduleRequest constructor
   **/
  private LoanRescheduleRequest(final Loan loan, final Integer statusEnum,
      final Integer rescheduleFromInstallment,
      final LocalDate rescheduleFromDate, final Boolean recalculateInterest,
      final CodeValue rescheduleReasonCodeValue,
      final String rescheduleReasonComment, final LocalDate submittedOnDate,
      final User submittedByUser,
      final LocalDate approvedOnDate, final User approvedByUser, final LocalDate rejectedOnDate,
      User rejectedByUser) {
    this.loan = loan;
    this.statusEnum = statusEnum;
    this.rescheduleFromInstallment = rescheduleFromInstallment;
    this.rescheduleFromDate = rescheduleFromDate;
    this.rescheduleReasonCodeValue = rescheduleReasonCodeValue;
    this.rescheduleReasonComment = rescheduleReasonComment;
    this.submittedOnDate = submittedOnDate;
    this.submittedByUser = submittedByUser;
    this.approvedOnDate = approvedOnDate;
    this.approvedByUser = approvedByUser;
    this.rejectedOnDate = rejectedOnDate;
    this.rejectedByUser = rejectedByUser;
    this.recalculateInterest = recalculateInterest;
  }

  /**
   * @return a new instance of the LoanRescheduleRequest class
   **/
  public static LoanRescheduleRequest instance(final Loan loan, final Integer statusEnum,
      final Integer rescheduleFromInstallment,
      final LocalDate rescheduleFromDate, final Boolean recalculateInterest,
      final CodeValue rescheduleReasonCodeValue,
      final String rescheduleReasonComment, final LocalDate submittedOnDate,
      final User submittedByUser,
      final LocalDate approvedOnDate, final User approvedByUser, final LocalDate rejectedOnDate,
      User rejectedByUser) {

    return new LoanRescheduleRequest(loan, statusEnum, rescheduleFromInstallment,
        rescheduleFromDate, recalculateInterest,
        rescheduleReasonCodeValue, rescheduleReasonComment, submittedOnDate, submittedByUser,
        approvedOnDate, approvedByUser,
        rejectedOnDate, rejectedByUser);
  }

  /**
   * @return the reschedule request loan object
   **/
  public Loan getLoan() {
    return this.loan;
  }

  /**
   * @return the status enum
   **/
  public Integer getStatusEnum() {
    return this.statusEnum;
  }

  /**
   * @return installment number of the rescheduling start point
   **/
  public Integer getRescheduleFromInstallment() {
    return this.rescheduleFromInstallment;
  }

  /**
   * @return due date of the rescheduling start point
   **/
  public LocalDate getRescheduleFromDate() {
    return this.rescheduleFromDate;
  }

  /**
   * @return the reschedule reason code value object
   **/
  public CodeValue getRescheduleReasonCodeValue() {
    return this.rescheduleReasonCodeValue;
  }

  /**
   * @return the reschedule reason comment added by the "submittedByUser"
   **/
  public String getRescheduleReasonComment() {
    return this.rescheduleReasonComment;
  }

  /**
   * @return the date the request was submitted
   **/
  public LocalDate getSubmittedOnDate() {
    return this.submittedOnDate;
  }

  /**
   * @return the user that submitted the request
   **/
  public User getSubmittedByUser() {
    return this.submittedByUser;
  }

  /**
   * @return the date the request was approved
   **/
  public LocalDate getApprovedOnDate() {
    return this.approvedOnDate;
  }

  /**
   * @return the user that approved the request
   **/
  public User getApprovedByUser() {
    return this.approvedByUser;
  }

  /**
   * @return the date the request was rejected
   **/
  public LocalDate getRejectedOnDate() {
    return this.rejectedOnDate;
  }

  /**
   * @return the recalculate interest option (true/false)
   **/
  public Boolean getRecalculateInterest() {
    boolean recalculateInterest = false;

    if (this.recalculateInterest != null) {
      recalculateInterest = this.recalculateInterest;
    }

    return recalculateInterest;
  }

  /**
   * @return the user that rejected the request
   **/
  public User getRejectedByUser() {
    return this.rejectedByUser;
  }

  /**
   * change the status of the loan reschedule request to approved, also updating the approvedByUser
   * and approvedOnDate properties
   *
   * @param approvedByUser the user who approved the request
   * @param approvedOnDate the date of the approval
   **/
  public void approve(final User approvedByUser, final LocalDate approvedOnDate) {

    if (approvedOnDate != null) {
      this.approvedByUser = approvedByUser;
      this.approvedOnDate = approvedOnDate;
      this.statusEnum = LoanStatus.APPROVED.getValue();
    }
  }

  /**
   * change the status of the loan reschedule request to rejected, also updating the approvedByUser
   * and approvedOnDate properties
   *
   * @param approvedByUser the user who approved the request
   * @param approvedOnDate the date of the approval
   **/
  public void reject(final User approvedByUser, final LocalDate approvedOnDate) {

    if (approvedOnDate != null) {
      this.rejectedByUser = approvedByUser;
      this.rejectedOnDate = approvedOnDate;
      this.statusEnum = LoanStatus.REJECTED.getValue();
    }
  }

  public void updateLoanRescheduleRequestToTermVariationMappings(
      final List<LoanRescheduleRequestToTermVariationMapping> mapping) {
    this.loanRescheduleRequestToTermVariationMappings.addAll(mapping);
  }

  public Set<LoanRescheduleRequestToTermVariationMapping> getLoanRescheduleRequestToTermVariationMappings() {
    return this.loanRescheduleRequestToTermVariationMappings;
  }

  public LoanTermVariations getDueDateTermVariationIfExists() {
    if (this.loanRescheduleRequestToTermVariationMappings != null
        && this.loanRescheduleRequestToTermVariationMappings.size() > 0) {
      for (LoanRescheduleRequestToTermVariationMapping mapping : this.loanRescheduleRequestToTermVariationMappings) {
        if (mapping.getLoanTermVariations().getTermType().isDueDateVariation()) {
          return mapping.getLoanTermVariations();
        }
      }
    }
    return null;
  }
}
