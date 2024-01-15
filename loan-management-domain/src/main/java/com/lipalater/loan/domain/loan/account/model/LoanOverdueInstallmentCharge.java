package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_overdue_installment_charge")
public class LoanOverdueInstallmentCharge extends BaseEntity<LoanOverdueInstallmentCharge> {

  @Serial
  private static final long serialVersionUID = 4693882961064192275L;

  @OneToOne(optional = false)
  @JoinColumn(name = "loan_charge_id", referencedColumnName = "id", nullable = false)
  private LoanCharge loancharge;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_schedule_id", referencedColumnName = "id", nullable = false)
  private LoanRepaymentScheduleInstallment installment;
  @Column(name = "frequency_number")
  private Integer frequencyNumber;

  public LoanOverdueInstallmentCharge() {

  }

  public LoanOverdueInstallmentCharge(final LoanCharge loancharge,
      final LoanRepaymentScheduleInstallment installment,
      final Integer frequencyNumber) {
    this.loancharge = loancharge;
    this.installment = installment;
    this.frequencyNumber = frequencyNumber;
  }

  public void updateLoanRepaymentScheduleInstallment(
      LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment) {
    this.installment = loanRepaymentScheduleInstallment;
  }

}
