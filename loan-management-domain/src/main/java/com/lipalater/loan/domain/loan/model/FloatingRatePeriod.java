package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.product.loan.FloatingRateDTO;
import com.lipalater.loan.dto.product.loan.data.FloatingRatePeriodData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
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
@Table(name = "m_floating_rates_periods")
public class FloatingRatePeriod extends AuditableEntity<FloatingRatePeriod> {

  @Serial
  private static final long serialVersionUID = 878730168031915440L;
  @ManyToOne
  @JoinColumn(name = "floating_rates_id", nullable = false)
  private FloatingRate floatingRate;
  @Column(name = "from_date", nullable = false)
  private LocalDate fromDate;
  @Column(name = "interest_rate", scale = 6, precision = 19, nullable = false)
  private BigDecimal interestRate;
  @Column(name = "is_differential_to_base_lending_rate", nullable = false)
  private boolean isDifferentialToBaseLendingRate;
  @Column(name = "is_active", nullable = false)
  private boolean isActive;

  public FloatingRatePeriodData toData(final FloatingRateDTO floatingRateDTO) {

    BigDecimal interest = getInterestRate().add(floatingRateDTO.getInterestRateDiff());
    if (isDifferentialToBaseLendingRate()) {
      interest = interest.add(floatingRateDTO.fetchBaseRate(getFromDate()));
    }

    final Instant createdAt = getCreatedAt();
    final Instant updatedAt = getUpdatedAt();

    String createdBy = String.valueOf(getCreatedBy() != null ? getCreatedBy() : null);
    String updateBy = String.valueOf(getUpdatedBy() != null ? getUpdatedBy() : null);
    return new FloatingRatePeriodData(getId(), fromDate, interest,
        isDifferentialToBaseLendingRate(), isActive(), createdBy, createdAt,
        updateBy, updatedAt);
  }
}
