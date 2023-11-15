package com.lipalater.loan.dto.shared;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * Response to caller
 *
 * @author Tony Xia
 */
@Getter
@Setter
@ToString
public class Response implements Serializable {
    @Serial
    private static final long serialVersionUID = 5149188420294403500L;

    private boolean success;

    private String errCode;

    private String errMessage;

    protected Response() {
    }

    protected Response(boolean success, String errCode, String errMessage) {
        this.errCode = errCode;
        this.errMessage = errMessage;
        this.success = success;
    }

    public static Response buildSuccess() {
        return new Response(false, null, null);
    }

    public static Response buildFailure(String errCode, String errMessage) {
        return new Response(false, errCode, errMessage);
    }

    public static Response unauthorized(String message){
        return new Response(false, "401", message);
    }

    public static Response forbidden(String message){
        return new Response(false, "403", message);
    }

}
