package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.dto.data.CommonStatus;
import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.organization.role.data.RoleData;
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
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_role")
public class Role extends AuditableEntity<Role> {

  @Serial
  private static final long serialVersionUID = 3058250821611008858L;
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
  private CommonStatus status = CommonStatus.ACTIVE;
  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
      name = "org_role_permission",
      joinColumns = @JoinColumn(name = "role_id"),
      inverseJoinColumns = @JoinColumn(name = "permission_id")
  )
  private List<Permission> permissions = new ArrayList<>();

  public RoleData toData() {
    return new RoleData(
        getId(),
        getName(),
        getDescription(),
        getStatus(),
        getPermissions().stream().map(Permission::toData).collect(Collectors.toSet())
    );
  }
}
