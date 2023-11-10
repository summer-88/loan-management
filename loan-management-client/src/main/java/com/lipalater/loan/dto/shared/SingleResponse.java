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

    protected SingleResponse(boolean success, String errCode, String errMessage, T data) {
        super(success, errCode, errMessage);
        this.data = data;
    }

    public static <T extends Serializable> SingleResponse<T> failure(String errCode, String errMessage) {
        return new SingleResponse<>(false, errCode, errMessage, null);
    }

    public static <T extends Serializable> SingleResponse<T> of(T data) {
        return new SingleResponse<>(true, null, null, data);
    }

}
