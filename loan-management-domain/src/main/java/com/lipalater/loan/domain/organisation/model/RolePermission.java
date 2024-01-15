package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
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
public class RolePermission extends BaseEntity<RolePermission> {

  @Serial
  private static final long serialVersionUID = 6497761558909346969L;


  @NotNull
  @Column(name = "role_id", nullable = false)
  private Long roleId;

  @NotNull
  @Column(name = "permission_id", nullable = false)
  private Long permissionId;

}
