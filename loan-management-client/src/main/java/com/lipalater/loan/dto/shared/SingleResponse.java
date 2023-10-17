package com.lipalater.loan.dto.shared;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * Response with single record to return
 * <p/>
 * Created by Danny.Lee on 2017/11/1.
 */
@Getter
@Setter
@ToString
public class SingleResponse<T extends Serializable> extends Response {
    @Serial
    private static final long serialVersionUID = 5988770206888780415L;

    private T data;

    public static <T extends Serializable> SingleResponse<T> failure1(String errCode, String errMessage) {
        SingleResponse<T> response = new SingleResponse<>();
        response.setSuccess(false);
        response.setErrCode(errCode);
        response.setErrMessage(errMessage);
        return response;
    }

    public static <T extends Serializable> SingleResponse<T> ok(T data) {
        SingleResponse<T> response = new SingleResponse<>();
        response.setSuccess(true);
        response.setData(data);
        return response;
    }

}
