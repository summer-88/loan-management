package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.domain.common.enums.HttpType;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.util.List;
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
@Table(name = "org_permission")
public class PermissionEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 6096337085141683139L;

  @Column(name = "code")
  @NotBlank
  private String code;

  @Size(max = 255)
  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;

  @NotNull
  @Column(name = "type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private HttpType type;

  @Size(max = 255)
  @NotBlank
  @Column(name = "url")
  private String url;

  @ManyToMany(mappedBy = "permissions")
  @ToString.Exclude
  private List<RoleEntity> roles;
}
