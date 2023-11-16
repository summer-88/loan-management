package com.lipalater.loan.config;

import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.dto.shared.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler({BizException.class})
    public Response handleBizException(BizException e) {
        return Response.buildFailure(e.getErrCode(), e.getMessage());
    }

    @ExceptionHandler({NotFoundException.class})
    public Response handleNotFoundException(NotFoundException e) {
        return Response.buildFailure(e.getErrCode(), e.getMessage());
    }

    @ExceptionHandler({Exception.class})
    public Response handleException(Exception e) {
        log.error("internal error:", e);
        return Response.buildFailure(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Internal Exception");
    }
}
