package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.FloatingRateDTO;
import com.lipalater.loan.dto.loan.product.FloatingRatePeriodData;
import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class FloatingRate extends AuditableModel implements Entity<FloatingRate, Long> {

  @Serial
  private static final long serialVersionUID = -3115278087837671556L;

  private String name;

  private boolean isBaseLendingRate;

  private boolean isActive;

  private List<FloatingRatePeriod> floatingRatePeriods;

  public Collection<FloatingRatePeriodData> fetchInterestRates(
      final FloatingRateDTO floatingRateDTO) {
    Collection<FloatingRatePeriodData> applicableRates = new ArrayList<>();
    FloatingRatePeriod previousPeriod = null;
    boolean addPeriodData = false;
    for (FloatingRatePeriod floatingRatePeriod : this.floatingRatePeriods) {
      if (floatingRatePeriod.isActive()) {
        // will enter
        if (applicableRates.isEmpty() && floatingRateDTO.getStartDate()
            .isBefore(floatingRatePeriod.getFromDate())) {
          if (floatingRateDTO.isFloatingInterestRate()) {
            addPeriodData = true;
          }
          if (previousPeriod != null) {
            applicableRates.add(previousPeriod.toData(floatingRateDTO));
          } else if (!addPeriodData) {
            applicableRates.add(floatingRatePeriod.toData(floatingRateDTO));
          }
        }
        if (addPeriodData) {
          applicableRates.add(floatingRatePeriod.toData(floatingRateDTO));
        }
        previousPeriod = floatingRatePeriod;
      }
    }
    if (applicableRates.isEmpty() && previousPeriod != null) {
      applicableRates.add(previousPeriod.toData(floatingRateDTO));
    }
    return applicableRates;
  }

  @Override
  public Long id() {
    return getId();
  }
}
