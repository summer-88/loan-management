package com.lipalater.loan.dto.loan.product;

import cn.hutool.core.builder.CompareToBuilder;
import cn.hutool.core.builder.EqualsBuilder;
import cn.hutool.core.builder.HashCodeBuilder;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FloatingRatePeriodData implements Comparable<FloatingRatePeriodData>, Serializable {

    @Serial
    private static final long serialVersionUID = 7895204605497831530L;

    private Long id;
    private LocalDate fromDate;
    private BigDecimal interestRate;
    private boolean isDifferentialToBaseLendingRate;
    private boolean isActive;
    private String createdBy;
    private Instant createdAt;
    private String updateBy;
    private Instant updateAt;

    public FloatingRatePeriodData(Long id, LocalDate fromDate, BigDecimal interestRate, boolean isDifferentialToBaseLendingRate,
            boolean isActive, String createdBy, Instant createdAt, String updateBy, Instant updateAt) {
        this.id = id;
        this.fromDate = fromDate;
        this.interestRate = interestRate;
        this.isDifferentialToBaseLendingRate = isDifferentialToBaseLendingRate;
        this.isActive = isActive;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updateBy = updateBy;
        this.updateAt = updateAt;
    }

    @Override
    public int compareTo(final FloatingRatePeriodData obj) {
        if (obj == null) {
            return -1;
        }
        return new CompareToBuilder() //
                .append(this.id, obj.id) //
                .append(this.fromDate, obj.fromDate) //
                .append(this.isActive, obj.isActive) //
                .toComparison();
    }

    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatingRatePeriodData rhs)) {
            return false;
        }
      return new EqualsBuilder() //
                .append(this.id, rhs.id) //
                .append(this.fromDate, rhs.fromDate) //
                .append(this.isActive, rhs.isActive) //
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37) //
                .append(this.id) //
                .append(this.fromDate) //
                .append(this.isActive) //
                .toHashCode();
    }
}
