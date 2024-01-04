package com.lipalater.loan.infrastructure.system.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.util.HashSet;
import java.util.Set;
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
@Table(name = "sys_code", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"code_name"}, name = "code_name")})
public class CodeEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = 4656587524259887084L;

  @NotBlank
  @Column(name = "code_name", nullable = false, length = 128)
  private String name;

  @NotNull
  @Column(name = "is_system_defined")
  private Boolean systemDefined;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE, mappedBy = "code", orphanRemoval = true)
  private Set<CodeValueEntity> values = new HashSet<>();
}
