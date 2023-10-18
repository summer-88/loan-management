package com.lipalater.loan.dto.shared;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/**
 * Response with batch record to return,
 * usually use in conditional query
 * <p/>
 * Created by Tony on 2023/10/18.
 */
public class MultiResponse<T extends Serializable> extends Response {
    @Serial
    private static final long serialVersionUID = 6815567088868912122L;

    private List<T> data;

    public List<T> getData() {
        if (null == data) {
            return Collections.emptyList();
        }
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public boolean isEmpty() {
        return data == null || data.isEmpty();
    }

    public boolean isNotEmpty() {
        return !isEmpty();
    }

    public static <T extends  Serializable> MultiResponse<T> failure(String errCode, String errMessage) {
        MultiResponse<T> response = new MultiResponse<>();
        response.setSuccess(false);
        response.setErrCode(errCode);
        response.setErrMessage(errMessage);
        return response;
    }

    public static <T extends  Serializable> MultiResponse<T> of(List<T> data) {
        MultiResponse<T> response = new MultiResponse<>();
        response.setSuccess(true);
        response.setData(data);
        return response;
    }

}
