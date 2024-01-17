package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.organization.office.data.OfficeData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_office", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "name_org")})
public class Office extends AuditableEntity<Office> {

  @Serial
  private static final long serialVersionUID = -1406732384782892638L;
  @Size(max = 255)
  @NotBlank
  @Column(name = "name", nullable = false, length = 128)
  private String name;
  @Size(max = 255)
  @Column(name = "name_decorated", length = 128)
  private String nameDecorated;
  @NotNull
  @Column(name = "opening_date", nullable = false)
  private LocalDate openingDate;
  @Column(name = "hierarchy", length = 64)
  private Integer hierarchy;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private Office parent;


  public static Office create(Office parent, String name, LocalDate openingDate) {
    Office office = new Office();
    office.setParent(parent);
    office.setName(name);
    office.setOpeningDate(openingDate);
    return office;
  }

  public boolean identifiedBy(final Long id) {
    return getId().equals(id);
  }

  public Long getParentId() {
    return parent != null ? parent.getId() : null;
  }

  public String getParentName() {
    return parent != null ? parent.getName() : null;
  }

  public OfficeData toData() {
    return new OfficeData(getId(), getName(), getNameDecorated(), getOpeningDate(), getHierarchy(),
        getParentId(),
        getParentName());
  }

  public boolean isOpeningDateAfter(final LocalDate activationLocalDate) {
    return getOpeningDate().isAfter(activationLocalDate);
  }
}
