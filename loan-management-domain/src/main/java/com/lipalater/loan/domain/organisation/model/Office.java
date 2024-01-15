package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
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

  @OneToMany(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private List<Office> children = new ArrayList<>();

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

}
