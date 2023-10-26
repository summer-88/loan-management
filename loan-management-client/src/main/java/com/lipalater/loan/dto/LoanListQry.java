package com.lipalater.loan.dto;

import com.lipalater.loan.dto.shared.Query;
import lombok.Data;

@Data
public class LoanListQry extends Query {

    private Integer officeId;

    private String externalId;

    private Integer groupId;

    private String accountNo;

    private String disbursementFromDate;

    private String disbursementToDate;

    private Long modifiedSinceTimestamp;

    @Override
    public void getExecutor() {

    }
}
