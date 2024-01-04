package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

public class PostDatedChecks extends AuditableModel {

  @Serial
  private static final long serialVersionUID = 2411154316427705456L;

  @Getter
  @Setter
  private Loan loan;
  @Getter
  @Setter
  private LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment;
  @Getter
  private Long accountNo;
  @Getter
  private String bankName;
  @Getter
  private BigDecimal amount;
  private LocalDate repaymentDate;
  @Getter
  @Setter
  private Integer status;
  @Getter
  private Long checkNo;

  public PostDatedChecks() {
  }

  private PostDatedChecks(final Long accountNo, final String bankName, final BigDecimal amount,
      final LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment, final LocalDate date,
      final Loan loan,
      final Long checkNo) {
    this.bankName = bankName;
    this.accountNo = accountNo;
    this.amount = amount;
    this.loanRepaymentScheduleInstallment = loanRepaymentScheduleInstallment;
    this.repaymentDate = date;
    this.loan = loan;
    this.checkNo = checkNo;
  }

  public static PostDatedChecks instanceOf(final Long accountNo, final String bankName,
      final BigDecimal amount,
      final LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment, final Loan loan,
      final Long checkNo) {
    return new PostDatedChecks(accountNo, bankName, amount, loanRepaymentScheduleInstallment,
        loanRepaymentScheduleInstallment.getDueDate(), loan, checkNo);
  }


}
