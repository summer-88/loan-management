package com.lipalater.loan.dto.organization;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;

@Data
public class RoleListQry extends PageQuery {

    private String roleName;

    private String status;
}
