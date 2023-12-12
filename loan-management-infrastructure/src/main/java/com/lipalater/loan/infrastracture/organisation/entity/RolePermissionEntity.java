package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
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
@Table(name = "org_role_permission")
public class RolePermissionEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -7320531383111354367L;

  @NotNull
  @Column(name = "role_id", nullable = false)
  private Long roleId;

  @NotNull
  @Column(name = "permission_id", nullable = false)
  private Long permissionId;
}