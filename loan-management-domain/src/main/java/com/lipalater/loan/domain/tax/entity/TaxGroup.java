package com.lipalater.loan.domain.tax.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.tax.exception.TaxMappingNotFoundException;
import com.lipalater.loan.dto.tax.data.TaxGroupData;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;


@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_tax_group")
public class TaxGroup extends BaseEntity<TaxGroup> {

  @Serial
  private static final long serialVersionUID = 8390174847622605228L;

  @Column(name = "name", length = 100)
  private String name;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER, mappedBy = "taxGroup")
  private Set<TaxGroupMappings> taxGroupMappings = new HashSet<>();

  protected TaxGroup() {

  }

  private TaxGroup(final String name, final Set<TaxGroupMappings> taxGroupMappings) {
    this.name = name;
    this.taxGroupMappings = taxGroupMappings;
    taxGroupMappings.forEach(m -> m.setTaxGroup(this));
  }

  public static TaxGroup createTaxGroup(final String name,
      final Set<TaxGroupMappings> taxGroupMappings) {
    return new TaxGroup(name, taxGroupMappings);
  }

  public TaxGroupMappings findOneBy(final TaxGroupMappings groupMapping) {
    if (groupMapping.getId() != null) {
      for (TaxGroupMappings groupMappings : this.taxGroupMappings) {
        if (groupMappings.getId().equals(groupMapping.getId())) {
          return groupMappings;
        }
      }
      throw new TaxMappingNotFoundException(groupMapping.getId());
    }
    return null;
  }

  public TaxGroupData toData() {
    return new TaxGroupData(getId(), this.name, null, null);
  }

}
