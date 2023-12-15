package com.lipalater.loan.domain.exception;


import java.io.Serial;

/**
 * {@link BaseException} thrown when lending strategy mismatch occurs
 */
public class LoanProductGeneralRuleException extends BaseException {

    @Serial
    private static final long serialVersionUID = -4952732771011363669L;

    public LoanProductGeneralRuleException(String errorMsg, String errorMsgEnglish) {
        super("error.msg." + errorMsg, errorMsgEnglish);
    }
}
