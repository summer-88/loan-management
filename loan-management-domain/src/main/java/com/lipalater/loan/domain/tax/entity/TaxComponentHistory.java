package com.lipalater.loan.domain.tax.entity;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.tax.data.TaxComponentHistoryData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_tax_component_history")
public class TaxComponentHistory extends AuditableEntity<TaxComponentHistory> {

  @Serial
  private static final long serialVersionUID = -9057615179426737591L;

  @Column(name = "percentage", scale = 6, precision = 19, nullable = false)
  private BigDecimal percentage;

  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;

  @Column(name = "end_date", nullable = false)
  private LocalDate endDate;

  protected TaxComponentHistory() {

  }

  private TaxComponentHistory(final BigDecimal percentage, final LocalDate startDate,
      final LocalDate endDate) {
    this.percentage = percentage;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  public static TaxComponentHistory createTaxComponentHistory(final BigDecimal percentage,
      final LocalDate startDate,
      final LocalDate endDate) {
    return new TaxComponentHistory(percentage, startDate, endDate);
  }

  public LocalDate startDate() {
    return this.startDate;
  }

  public LocalDate endDate() {
    return this.endDate;
  }

  public boolean occursOnDayFromAndUpToAndIncluding(final LocalDate target) {
    if (this.endDate == null) {
      return target != null && target.isAfter(startDate());
    }
    return target != null && target.isAfter(startDate()) && !target.isAfter(endDate());
  }

  public TaxComponentHistoryData toData() {
    return new TaxComponentHistoryData(this.percentage, this.startDate, this.endDate);
  }

}
