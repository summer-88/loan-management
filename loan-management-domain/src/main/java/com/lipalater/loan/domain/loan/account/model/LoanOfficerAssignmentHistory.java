package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.organisation.model.Staff;
import java.time.LocalDate;

public class LoanOfficerAssignmentHistory extends AuditableModel {

  private Loan loan;

  private Staff loanOfficer;

  private LocalDate startDate;

  private LocalDate endDate;

  protected LoanOfficerAssignmentHistory() {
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

  public LocalDate getStartDate() {
    return this.startDate;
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

  public LocalDate getEndDate() {
    return this.endDate;
  }

  public boolean isSameLoanOfficer(final Staff staff) {
    return this.loanOfficer.sameIdentityAs(staff);
  }
}
