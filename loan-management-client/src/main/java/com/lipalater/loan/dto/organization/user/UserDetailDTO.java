package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.organization.role.RoleDTO;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetailDTO extends UserDTO {

  private List<RoleDTO> roles;
}
