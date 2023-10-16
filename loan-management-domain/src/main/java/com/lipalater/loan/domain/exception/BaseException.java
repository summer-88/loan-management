package com.lipalater.loan.domain.exception;

import lombok.Getter;

import java.io.Serial;

/**
 * Base Exception is the parent of all exceptions
 *
 * @author fulan.zjf 2017年10月22日 上午12:00:39
 */
@Getter
public abstract class BaseException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 5319618367824063398L;

    private final String errCode;

    BaseException(String errCode, String errMessage) {
        super(errMessage);
        this.errCode = errCode;
    }

    BaseException(String errCode, String errMessage, Throwable e) {
        super(errMessage, e);
        this.errCode = errCode;
    }

}
