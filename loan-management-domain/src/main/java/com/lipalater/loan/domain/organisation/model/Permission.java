package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.dto.organization.permission.data.PermissionData;
import com.lipalater.loan.dto.organization.permission.enums.HttpType;
import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_permission")
public class Permission extends BaseEntity<Permission> {

  @Serial
  private static final long serialVersionUID = 2924954326205558774L;
  @NotBlank
  @Column(name = "code")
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

  public PermissionData toData() {
    return new PermissionData(
        getId(),
        getCode(),
        getName(),
        getType(),
        getUrl()
    );
  }
}
