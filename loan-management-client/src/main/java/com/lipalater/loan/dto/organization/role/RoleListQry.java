package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;

@Data
public class RoleListQry extends PageQuery {

    private String roleName;

    private String status;
}
