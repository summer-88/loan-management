package com.lipalater.loan.domain.tax.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.tax.data.TaxGroupMappingsData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_tax_group_mappings")
public class TaxGroupMappings extends BaseEntity<TaxGroupMappings> {

  @Serial
  private static final long serialVersionUID = -7005039409129193314L;

  @ManyToOne
  @JoinColumn(name = "tax_group_id", nullable = false)
  private TaxGroup taxGroup;

  @ManyToOne
  @JoinColumn(name = "tax_component_id", nullable = false)
  private TaxComponent taxComponent;

  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;

  @Column(name = "end_date", nullable = true)
  private LocalDate endDate;

  protected TaxGroupMappings() {
  }

  private TaxGroupMappings(final TaxComponent taxComponent, final LocalDate startDate,
      final LocalDate endDate) {
    this.taxComponent = taxComponent;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  public static TaxGroupMappings createTaxGroupMappings(final TaxComponent taxComponent,
      final LocalDate startDate) {
    final LocalDate endDate = null;
    return new TaxGroupMappings(taxComponent, startDate, endDate);

  }

  public static TaxGroupMappings createTaxGroupMappings(final Long id,
      final TaxComponent taxComponent, final LocalDate endDate) {
    final LocalDate startDate = null;
    TaxGroupMappings groupMappings = new TaxGroupMappings(taxComponent, startDate, endDate);
    groupMappings.setId(id);
    return groupMappings;

  }

  public void update(final LocalDate endDate, final List<Map<String, Object>> changes) {
    if (endDate != null && this.endDate == null) {
      this.endDate = endDate;
      Map<String, Object> map = new HashMap<>();
      map.put("endDate", endDate);
      map.put("taxComponentId", this.getTaxComponent().getId());
      changes.add(map);
    }
  }

  public boolean occursOnDayFromAndUpToAndIncluding(final LocalDate target) {
    if (this.endDate == null) {
      return target != null && target.isAfter(startDate());
    }
    return target != null && target.isAfter(startDate()) && !target.isAfter(endDate());
  }


  public LocalDate startDate() {
    return this.startDate;
  }

  public LocalDate endDate() {
    return this.endDate;
  }

  public TaxGroupMappingsData toData() {
    return new TaxGroupMappingsData(
        getId(),
        getTaxComponent().toData(),
        getStartDate(),
        getEndDate()
    );
  }

}
