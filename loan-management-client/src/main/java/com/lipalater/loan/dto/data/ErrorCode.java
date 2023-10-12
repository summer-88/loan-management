package com.lipalater.loan.dto.data;

import lombok.Getter;

@Getter
public enum ErrorCode{
    B_CUSTOMER_COMPANY_NAME_CONFLICT("B_CUSTOMER_companyNameConflict", "客户公司名冲突");

    private final String errCode;
    private final String errDesc;

    private ErrorCode(String errCode, String errDesc) {
        this.errCode = errCode;
        this.errDesc = errDesc;
    }

}
