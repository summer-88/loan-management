package com.lipalater.loan.infrastructure.system.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "sys_code_value", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"code_id", "code_value"}, name = "code_value_duplicate")})
public class CodeValueEntity extends BaseEntity {

  @ManyToOne
  @JoinColumn(name = "code_id", nullable = false)
  @NotNull
  private CodeEntity code;

  @Column(name = "code_value", length = 128)
  @NotBlank
  private String label;

  @Column(name = "order_position")
  private int position;

  @Column(name = "code_description")
  private String description;

  @Column(name = "is_active")
  @NotNull
  private Boolean isActive;

  @Column(name = "is_default")
  @NotNull
  private Boolean isDefault;
}
