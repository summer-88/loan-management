package com.lipalater.loan.domain.organisation.model;


import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.organization.user.data.UserData;
import com.lipalater.loan.dto.organization.user.enums.UserStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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
@Table(name = "org_user")
public class User extends AuditableEntity<User> {

  @Serial
  private static final long serialVersionUID = -6360940800952823445L;

  @Size(max = 255)
  @NotBlank
  @Column(name = "user_name", nullable = false)
  private String userName;

  @Size(max = 255)
  @NotBlank
  @Column(name = "first_name", nullable = false)
  private String firstName;

  @Size(max = 255)
  @NotBlank
  @Column(name = "last_name", nullable = false)
  private String lastName;

  @Size(max = 255)
  @Email
  @NotBlank
  @Column(name = "email", nullable = false)
  private String email;

  @Size(max = 255)
  @NotBlank
  @Column(name = "password", nullable = false)
  private String password;
  @NotNull
  @Column(name = "status", nullable = false)
  @Enumerated(EnumType.STRING)
  private UserStatus status;
  @NotNull
  @ManyToOne(fetch = FetchType.EAGER, optional = false)
  @JoinColumn(name = "office_id", nullable = false)
  private Office office;
  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "staff_id")
  private Staff staff;
  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
      name = "org_user_role",
      joinColumns = @JoinColumn(name = "user_id"),
      inverseJoinColumns = @JoinColumn(name = "role_id")
  )
  private List<Role> roles = new ArrayList<>();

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

  public Set<String> permissions() {
    return roles.stream().flatMap(role -> role.getPermissions().stream())
        .map(p -> "ROLE_" + p.getCode()).collect(Collectors.toSet());
  }

  public UserData toData() {
    return new UserData(
        getId(),
        getUserName(),
        getFirstName(),
        getLastName(),
        getEmail(),
        getPassword(),
        getStatus(),
        getOffice() != null ? getOffice().toData() : null,
        getStaff() != null ? getStaff().toData() : null,
        getRoles().stream().map(Role::toData).collect(Collectors.toSet())
    );
  }
}
