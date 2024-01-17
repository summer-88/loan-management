package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class PostInterestClosingDateException extends BaseException {

    public PostInterestClosingDateException() {
        super("error.msg.postInterest.notDone", "Please do a post interest on the closing date");
    }
}
