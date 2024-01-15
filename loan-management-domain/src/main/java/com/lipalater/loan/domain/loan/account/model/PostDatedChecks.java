package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_repayment_with_post_dated_checks")
public class PostDatedChecks extends BaseEntity<PostDatedChecks> {

  @Serial
  private static final long serialVersionUID = 2411154316427705456L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", referencedColumnName = "id", nullable = false)
  private Loan loan;
  @ManyToOne(optional = false)
  @JoinColumn(name = "repayment_id", referencedColumnName = "id", nullable = false)
  private LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment;
  @Column(name = "account_no", nullable = false, length = 10)
  private Long accountNo;
  @Column(name = "bank_name", nullable = false, length = 100)
  private String bankName;
  @Column(name = "amount", scale = 6, precision = 19)
  private BigDecimal amount;
  @Column(name = "repayment_date", nullable = false)
  private LocalDate repaymentDate;
  @Column(name = "status", columnDefinition = "0")
  private Integer status;
  @Column(name = "check_no", nullable = false, unique = true)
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
