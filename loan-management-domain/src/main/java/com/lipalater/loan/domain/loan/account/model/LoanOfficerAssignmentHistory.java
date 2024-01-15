package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.organisation.model.Staff;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_officer_assignment_history")
public class LoanOfficerAssignmentHistory extends BaseEntity<LoanOfficerAssignmentHistory> {

  @Serial
  private static final long serialVersionUID = -3064204870171607414L;

  @ManyToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private Loan loan;

  @ManyToOne
  @JoinColumn(name = "loan_officer_id", nullable = true)
  private Staff loanOfficer;
  @Column(name = "start_date")
  private LocalDate startDate;
  @Column(name = "end_date")
  private LocalDate endDate;

  public LoanOfficerAssignmentHistory() {
    //
  }

  private LoanOfficerAssignmentHistory(final Loan loan, final Staff loanOfficer,
      final LocalDate startDate, final LocalDate endDate) {
    this.loan = loan;
    this.loanOfficer = loanOfficer;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  public static LoanOfficerAssignmentHistory createNew(final Loan loan, final Staff loanOfficer,
      final LocalDate startDate) {
    return new LoanOfficerAssignmentHistory(loan, loanOfficer, startDate, null);
  }

  public void updateLoanOfficer(final Staff loanOfficer) {
    this.loanOfficer = loanOfficer;
  }

  public void updateStartDate(final LocalDate startDate) {
    this.startDate = startDate;
  }

  public void updateEndDate(final LocalDate endDate) {
    this.endDate = endDate;
  }

  public boolean matchesStartDateOf(final LocalDate matchingDate) {
    return getStartDate().isEqual(matchingDate);
  }

  public boolean hasStartDateBefore(final LocalDate matchingDate) {
    return matchingDate.isBefore(getStartDate());
  }

  public boolean isCurrentRecord() {
    return this.endDate == null;
  }

  /**
   * If endDate is null then return false.
   *
   * @param compareDate
   * @return
   */
  public boolean isEndDateAfter(final LocalDate compareDate) {
    return this.endDate.isAfter(compareDate);
  }

  public boolean isSameLoanOfficer(final Staff staff) {
    return this.loanOfficer.sameIdentityAs(staff);
  }
}
