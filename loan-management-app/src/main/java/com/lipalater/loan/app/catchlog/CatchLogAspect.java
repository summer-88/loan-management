package com.lipalater.loan.app.catchlog;


import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.SysException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Description   :  Catching and Logging
 * @author        :  Frank Zhang
 * @CreateDate    :  2020/11/09
 * @version       :  1.0
 */
@Aspect
@Slf4j
@Component
@Order(1)
public class CatchLogAspect {

    /**
     *  <a href="https://blog.csdn.net/zhengchao1991/article/details/53391244">The syntax of pointcut </a>
     */
    @Pointcut("@within(CatchAndLog) && execution(public * *(..))")
    public void pointcut() {
    }

    @Around(value = "pointcut()")
    public Object around(ProceedingJoinPoint joinPoint) {
        long startTime = System.currentTimeMillis();

        logRequest(joinPoint);

        Object response = null;
        try {
            response = joinPoint.proceed();
        } catch (Throwable e) {
            response = handleException(joinPoint, e);
        } finally {
            logResponse(startTime, response);
        }

        return response;
    }

    private Object handleException(ProceedingJoinPoint joinPoint, Throwable e) {
        MethodSignature ms = (MethodSignature) joinPoint.getSignature();
        Class<?> returnType = ms.getReturnType();

        if (e instanceof BizException bizException) {
            log.warn("BIZ EXCEPTION : {}", bizException.getMessage());
            // 在Debug的时候，对于BizException也打印堆栈
            if (log.isDebugEnabled()) {
                log.error(bizException.getMessage(), bizException);
            }

        } else if (e instanceof SysException sysException) {
            log.error("SYS EXCEPTION: {}",sysException.getMessage(), sysException);

        }

        log.error("UNKNOWN EXCEPTION: {}", e.getMessage(), e);
        return new Object();
    }


    private void logResponse(long startTime, Object response) {
        try {
            long endTime = System.currentTimeMillis();
            if (log.isDebugEnabled()) {
                log.debug("RESPONSE: {}", response);
                log.debug("COST: {}ms", (endTime - startTime));
            }
        } catch (Exception e) {
            //swallow it
            log.error("logResponse error: {}", e.getMessage() , e);
        }
    }

    private void logRequest(ProceedingJoinPoint joinPoint) {
      if (!log.isDebugEnabled()) {
        return;
      }

      try {
            log.debug("START PROCESSING: {}", joinPoint.getSignature().toShortString());
            Object[] args = joinPoint.getArgs();
            for (Object arg : args) {
                log.debug("REQUEST: {}", arg);
            }
        } catch (Exception e) {
            //swallow it
            log.error("logReqeust error: {}", e.getMessage() , e);
        }
    }

}
