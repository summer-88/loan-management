package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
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
@Table(name = "m_loan_overdue_installment_charge")
public class LoanOverdueInstallmentChargeEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 5140726036479332218L;

  @OneToOne(optional = false)
  @JoinColumn(name = "loan_charge_id", referencedColumnName = "id", nullable = false)
  private LoanChargeEntity loanCharge;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_schedule_id", referencedColumnName = "id", nullable = false)
  private LoanRepaymentScheduleInstallmentEntity installment;

  @Column(name = "frequency_number")
  private Integer frequencyNumber;

}
