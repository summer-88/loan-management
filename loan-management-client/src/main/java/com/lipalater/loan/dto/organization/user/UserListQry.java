package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;

@Data
public class UserListQry extends PageQuery {

    private Integer officeId;

    private String fullName;

    private String phoneNumber;

    private String status;
}
