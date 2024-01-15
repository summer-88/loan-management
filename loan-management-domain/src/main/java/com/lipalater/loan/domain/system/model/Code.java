package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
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
import java.util.Set;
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
@Table(name = "sys_code", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"code_name"}, name = "code_name")})
public class Code extends BaseEntity<Code> {

  @Serial
  private static final long serialVersionUID = -9029172928504128098L;
  @NotBlank
  @Column(name = "code_name", nullable = false, length = 128)
  private String name;
  @NotNull
  @Column(name = "is_system_defined", nullable = false)
  private Boolean systemDefined = false;
  @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "code", orphanRemoval = true)
  private Set<CodeValue> values;
}
