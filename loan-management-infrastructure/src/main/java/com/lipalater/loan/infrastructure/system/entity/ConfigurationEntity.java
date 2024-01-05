package com.lipalater.loan.infrastructure.system.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "sys_configuration")
public class ConfigurationEntity extends AuditableEntity {

  @Column(name = "name", nullable = false)
  @NotBlank
  private String name;

  @Column(name = "enabled", nullable = false)
  @NotNull
  private Boolean enabled;

  @Column(name = "value")
  private Long value;

  @Column(name = "date_value")
  private LocalDate dateValue;

  @Column(name = "string_value")
  private String stringValue;

  @Column(name = "description")
  private String description;

  @Column(name = "is_trap_door", nullable = false)
  @NotNull
  private Boolean isTrapDoor;
}
