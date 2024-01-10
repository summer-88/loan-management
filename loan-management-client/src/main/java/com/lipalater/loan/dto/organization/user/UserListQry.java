package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserListQry extends PageQuery {

  private Long officeId;

  private String fullName;

  private String status;
}
