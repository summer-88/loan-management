package com.lipalater.loan.domain.exception;

import java.io.Serial;

public class NotFoundException extends BaseException{
    @Serial
    private static final long serialVersionUID = 992698071000512381L;

    private static final String DEFAULT_ERR_CODE = "NOT_FOUND";

    public NotFoundException(String errMessage) {
        super(DEFAULT_ERR_CODE, errMessage);
    }

}
