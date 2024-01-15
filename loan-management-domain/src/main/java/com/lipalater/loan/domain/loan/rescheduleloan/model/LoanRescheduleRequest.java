package com.lipalater.loan.domain.loan.rescheduleloan.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanRescheduleRequestToTermVariationMapping;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_reschedule_request_term_variations_mapping")
public class LoanRescheduleRequest extends BaseEntity<LoanRescheduleRequest> {

  @Serial
  private static final long serialVersionUID = -8154486939494116248L;

  @ManyToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private Loan loan;

  @Column(name = "status_enum", nullable = false)
  private Integer statusEnum;

  @Column(name = "reschedule_from_installment")
  private Integer rescheduleFromInstallment;

  @Column(name = "reschedule_from_date")
  private LocalDate rescheduleFromDate;

  @Column(name = "recalculate_interest")
  private Boolean recalculateInterest;

  @ManyToOne
  @JoinColumn(name = "reschedule_reason_cv_id")
  private CodeValue rescheduleReasonCodeValue;

  @Column(name = "reschedule_reason_comment")
  private String rescheduleReasonComment;

  @Column(name = "submitted_on_date")
  private LocalDate submittedOnDate;

  @ManyToOne
  @JoinColumn(name = "submitted_by_user_id")
  private User submittedByUser;

  @Column(name = "approved_on_date")
  private LocalDate approvedOnDate;

  @ManyToOne
  @JoinColumn(name = "approved_by_user_id")
  private User approvedByUser;

  @Column(name = "rejected_on_date")
  private LocalDate rejectedOnDate;

  @ManyToOne
  @JoinColumn(name = "rejected_by_user_id")
  private User rejectedByUser;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER, mappedBy = "loanRescheduleRequest")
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

}
