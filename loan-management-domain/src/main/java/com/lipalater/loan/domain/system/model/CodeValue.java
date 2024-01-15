package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@NoArgsConstructor
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "sys_code_value", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"code_id", "code_value"}, name = "code_value_duplicate")})
public class CodeValue extends BaseEntity<CodeValue> {

  @Serial
  private static final long serialVersionUID = -6110782904086220344L;
  @Transient
  private Long codeId;

  @NotNull
  @ManyToOne
  @JoinColumn(name = "code_id", nullable = false)
  private Code code;

  @NotBlank
  @Column(name = "code_value", nullable = false, length = 128)
  private String label;
  @Column(name = "order_position")
  private Integer position = 0;
  @Column(name = "code_description")
  private String description;
  @NotNull
  @Column(name = "is_active", nullable = false)
  private Boolean isActive = true;
  @NotNull
  @Column(name = "is_default", nullable = false)
  private Boolean isDefault = false;
}
