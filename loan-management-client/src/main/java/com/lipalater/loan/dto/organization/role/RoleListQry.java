package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleListQry extends PageQuery {

  private String roleName;

  private String status;
}
