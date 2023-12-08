package com.lipalater.loan.domain.organisation.model;


import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.organisation.enums.UserStatus;
import com.lipalater.loan.domain.shared.Entity;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Data;

@Data
public class User extends AuditableModel implements Entity<User, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = -6360940800952823445L;

  private Long id;

  @Size(max = 255)
  private String userName;

  @Size(max = 255)
  private String firstName;

  @Size(max = 255)
  private String lastName;

  @Size(max = 255)
  private String email;

  @Size(max = 255)
  private String password;

  private UserStatus status;

  private Office office;

  private Staff staff;

  private List<Role> roles;

  @Override
  public Long id() {
    return id;
  }

  public boolean isEnabled() {
    return status.equals(UserStatus.ACTIVE);
  }

  public boolean isAccountNonLocked() {
    return !status.equals(UserStatus.LOCKED);
  }

  public Set<String> permissions() {
    return roles.stream().flatMap(role -> role.getPermissions().stream())
        .map(p -> "ROLE_" + p.getCode()).collect(Collectors.toSet());
  }
}
