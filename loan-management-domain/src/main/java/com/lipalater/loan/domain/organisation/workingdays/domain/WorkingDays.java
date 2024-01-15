package com.lipalater.loan.domain.organisation.workingdays.domain;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "m_working_days")
public class WorkingDays extends BaseEntity<WorkingDays> {

  @Serial
  private static final long serialVersionUID = -3945705930518724090L;

  @Column(name = "recurrence", length = 100, nullable = true)
  private String recurrence;

  @Column(name = "repayment_rescheduling_enum", nullable = false)
  private Integer repaymentReschedulingType;

  @Column(name = "extend_term_daily_repayments", nullable = false)
  private Boolean extendTermForDailyRepayments;

  @Column(name = "extend_term_holiday_repayment", nullable = false)
  private Boolean extendTermForRepaymentsOnHolidays;

  public WorkingDays() {

  }

  protected WorkingDays(final String recurrence, final Integer repaymentReschedulingType,
      final Boolean extendTermForDailyRepayments,
      final Boolean extendTermForRepaymentsOnHolidays) {
    this.recurrence = recurrence;
    this.repaymentReschedulingType = repaymentReschedulingType;
    this.extendTermForDailyRepayments = extendTermForDailyRepayments;
    this.extendTermForRepaymentsOnHolidays = extendTermForRepaymentsOnHolidays;
  }

}
