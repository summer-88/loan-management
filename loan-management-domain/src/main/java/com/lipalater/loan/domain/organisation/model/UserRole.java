package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRole implements Entity<UserRole, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = -2176217320514450458L;

  private Long id;

  private User user;

  private Role role;

  @Override
  public Long id() {
    return id;
  }
}
