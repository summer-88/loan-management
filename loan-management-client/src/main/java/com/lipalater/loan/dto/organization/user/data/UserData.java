package com.lipalater.loan.dto.organization.user.data;

import com.lipalater.loan.dto.organization.office.data.OfficeData;
import com.lipalater.loan.dto.organization.role.data.RoleData;
import com.lipalater.loan.dto.organization.staff.data.StaffData;
import com.lipalater.loan.dto.organization.user.enums.UserStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserData implements Serializable {

  @Serial
  private static final long serialVersionUID = 2336162833453856136L;

  private Long id;

  private String userName;

  private String firstName;

  private String lastName;

  private String email;

  private String password;

  private UserStatus status;

  private OfficeData office;

  private StaffData staff;

  private Set<RoleData> roles;

  public Set<String> permissions() {
    return roles.stream().flatMap(role -> role.getPermissions().stream())
        .map(p -> "ROLE_" + p.getCode()).collect(Collectors.toSet());
  }

  public boolean isEnabled() {
    return status.equals(UserStatus.ACTIVE);
  }

  public boolean isAccountNonLocked() {
    return !status.equals(UserStatus.LOCKED);
  }

  public Long getOfficeId() {
    return office != null ? office.getId() : null;
  }

  public String getOfficeName() {
    return office != null ? office.getName() : null;
  }
}
