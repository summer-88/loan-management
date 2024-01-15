package com.lipalater.loan.domain.organisation.holiday.domain;


import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.organisation.model.Office;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_holiday", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "holiday_name")})
public class Holiday extends BaseEntity<Holiday> {

  @Serial
  private static final long serialVersionUID = 9206341903830928885L;

  @Column(name = "name", unique = true, nullable = false, length = 100)
  private String name;

  @Column(name = "from_date", nullable = false)
  private LocalDate fromDate;

  @Column(name = "to_date", nullable = false)
  private LocalDate toDate;

  @Column(name = "repayments_rescheduled_to", nullable = true)
  private LocalDate repaymentsRescheduledTo;

  @Column(name = "rescheduling_type", nullable = false)
  private int reschedulingType;

  @Column(name = "status_enum", nullable = false)
  private Integer status;

  @Column(name = "processed", nullable = false)
  private boolean processed;

  @Column(name = "description", length = 100)
  private String description;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(name = "m_holiday_office", joinColumns = @JoinColumn(name = "holiday_id"), inverseJoinColumns = @JoinColumn(name = "office_id"))
  private Set<Office> offices;

  private Holiday(final String name, final LocalDate fromDate, final LocalDate toDate,
      final LocalDate repaymentsRescheduledTo,
      final Integer status, final boolean processed, final String description,
      final Set<Office> offices,
      final int reschedulingType) {
    if (StringUtils.isNotBlank(name)) {
      this.name = name.trim();
    }

    if (fromDate != null) {
      this.fromDate = fromDate;
    }

    if (toDate != null) {
      this.toDate = toDate;
    }

    if (repaymentsRescheduledTo != null) {
      this.repaymentsRescheduledTo = repaymentsRescheduledTo;
    }

    this.status = status;
    this.processed = processed;

    if (StringUtils.isNotBlank(name)) {
      this.description = description.trim();
    } else {
      this.description = null;
    }

    if (offices != null) {
      this.offices = offices;
    }
    this.reschedulingType = reschedulingType;
  }

  public Holiday() {
  }

  public boolean update(final Set<Office> newOffices) {
    if (newOffices == null) {
      return false;
    }

    boolean updated = false;
    if (this.offices != null) {
      final Set<Office> currentSetOfOffices = new HashSet<>(this.offices);
      final Set<Office> newSetOfOffices = new HashSet<>(newOffices);

      if (!currentSetOfOffices.equals(newSetOfOffices)) {
        updated = true;
        this.offices = newOffices;
      }
    } else {
      updated = true;
      this.offices = newOffices;
    }
    return updated;
  }

  public LocalDate getRepaymentsRescheduledToLocalDate() {
    return this.repaymentsRescheduledTo;
  }

  public LocalDate getFromDateLocalDate() {
    return this.fromDate;
  }

  public LocalDate getToDateLocalDate() {
    return this.toDate;
  }

  public void processed() {
    this.processed = true;
  }


  public RescheduleType getReScheduleType() {
    return RescheduleType.fromInt(this.reschedulingType);
  }

}
