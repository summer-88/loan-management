package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleListQry extends PageQuery {

  private String roleName;

  private String status;
}
