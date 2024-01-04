package com.lipalater.loan.domain.loan.account.data;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleModel;
import java.util.List;


/**
 * Transfer object to return the schedule after generation of schedule
 */
public final class LoanScheduleDTO {

  private final List<LoanRepaymentScheduleInstallment> installments;
  private final LoanScheduleModel loanScheduleModel;

  private LoanScheduleDTO(final List<LoanRepaymentScheduleInstallment> installments,
      final LoanScheduleModel loanScheduleModel) {
    this.installments = installments;
    this.loanScheduleModel = loanScheduleModel;
  }

  public static LoanScheduleDTO from(final List<LoanRepaymentScheduleInstallment> installments,
      final LoanScheduleModel loanScheduleModel) {
    return new LoanScheduleDTO(installments, loanScheduleModel);
  }

  public List<LoanRepaymentScheduleInstallment> getInstallments() {
    return this.installments;
  }

  public LoanScheduleModel getLoanScheduleModel() {
    return this.loanScheduleModel;
  }

}
