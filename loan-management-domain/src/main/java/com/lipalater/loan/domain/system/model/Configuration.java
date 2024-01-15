package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "sys_configuration")
public class Configuration extends BaseEntity<Configuration> {

  @Serial
  private static final long serialVersionUID = -6110782904086220344L;

  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;

  @NotNull
  @Column(name = "enabled", nullable = false)
  private Boolean enabled;

  @Column(name = "value")
  private Long value;

  @Column(name = "date_value")
  private LocalDate dateValue;

  @Column(name = "string_value")
  private String stringValue;

  @Column(name = "description")
  private String description;

  @NotNull
  @Column(name = "is_trap_door", nullable = false)
  private Boolean trapDoor;

}
