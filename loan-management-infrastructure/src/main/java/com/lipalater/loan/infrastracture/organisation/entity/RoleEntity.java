package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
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
@Table(name = "org_role")
public class RoleEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = 4452414197148965634L;

  @Size(max = 255)
  @NotBlank
  @Column(name = "name")
  private String name;

  @Size(max = 255)
  @NotBlank
  @Column(name = "description")
  private String description;

  @NotNull
  @Column(name = "status", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private CommonStatus status;

  @ManyToMany(mappedBy = "roles")
  @ToString.Exclude
  private List<UserEntity> users;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(
      name = "org_role_permission",
      joinColumns = @JoinColumn(name = "role_id"),
      inverseJoinColumns = @JoinColumn(name = "permission_id")
  )
  @ToString.Exclude
  private List<PermissionEntity> permissions;
}