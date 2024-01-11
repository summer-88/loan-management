package com.lipalater.loan.domain.organisation.holiday.domain;


import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

@Getter
@Setter
public class Holiday extends BaseModel implements Entity<Holiday, Long> {

  @Serial
  private static final long serialVersionUID = 9206341903830928885L;

  private String name;

  private LocalDate fromDate;

  private LocalDate toDate;

  private LocalDate repaymentsRescheduledTo;

  private int reschedulingType;

  private Integer status;

  private boolean processed;

  private String description;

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

  @Override
  public Long id() {
    return null;
  }
}
