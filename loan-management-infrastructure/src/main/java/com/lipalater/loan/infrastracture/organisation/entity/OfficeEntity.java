package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_office", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "name_org")})
public class OfficeEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -3529908063928558125L;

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
  @ToString.Exclude
  private OfficeEntity parent;
}