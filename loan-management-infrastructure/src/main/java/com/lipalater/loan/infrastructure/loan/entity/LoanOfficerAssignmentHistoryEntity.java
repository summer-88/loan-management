package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.organisation.entity.StaffEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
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
@Table(name = "m_loan_officer_assignment_history")
public class LoanOfficerAssignmentHistoryEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = 6113433108509294708L;

  @ManyToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @ManyToOne
  @JoinColumn(name = "loan_officer_id", nullable = true)
  private StaffEntity loanOfficer;

  @Column(name = "start_date")
  private LocalDate startDate;

  @Column(name = "end_date")
  private LocalDate endDate;
}
