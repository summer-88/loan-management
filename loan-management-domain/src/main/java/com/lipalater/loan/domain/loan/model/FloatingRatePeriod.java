package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.FloatingRateDTO;
import com.lipalater.loan.dto.loan.product.FloatingRatePeriodData;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class FloatingRatePeriod extends AuditableModel implements Entity<FloatingRatePeriod, Long> {

  @Serial
  private static final long serialVersionUID = 878730168031915440L;

  private FloatingRate floatingRate;

  private LocalDate fromDate;

  private BigDecimal interestRate;

  private boolean isDifferentialToBaseLendingRate;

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

  @Override
  public Long id() {
    return getId();
  }
}
