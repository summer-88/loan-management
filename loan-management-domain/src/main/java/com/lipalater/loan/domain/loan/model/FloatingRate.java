package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.product.loan.FloatingRateDTO;
import com.lipalater.loan.dto.product.loan.data.FloatingRatePeriodData;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_floating_rates", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "unq_name")})
public class FloatingRate extends AuditableEntity<FloatingRate> {

  @Serial
  private static final long serialVersionUID = -3115278087837671556L;
  @Column(name = "name", length = 200, unique = true, nullable = false)
  private String name;
  @Column(name = "is_base_lending_rate", nullable = false)
  private boolean baseLendingRate;
  @Column(name = "is_active", nullable = false)
  private boolean active;
  @OrderBy(value = "fromDate,id")
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "floatingRate", orphanRemoval = true, fetch = FetchType.EAGER)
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
}
