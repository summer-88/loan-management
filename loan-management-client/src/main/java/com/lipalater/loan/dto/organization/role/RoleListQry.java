package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RoleListQry extends PageQuery {

    private String roleName;

    private String status;
}
