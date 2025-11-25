package com.xiaosa.crud27.aop;

import com.xiaosa.crud27.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class GlobalExceptionLogging {
    @AfterThrowing(pointcut = "execution(* com.xiaosa.crud27.controller.*.*(..))", throwing = "e")
    public void handleException(JoinPoint joinPoint, Exception e) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        if (e instanceof BusinessException) {
            log.warn("BusinessException:{}:{} Exception Message:{}\n Parameters:{}  ",
                    signature.getDeclaringTypeName(),signature.getName(),
                    e.getMessage(),
                    Arrays.toString(joinPoint.getArgs()));
        }
        else {
            log.error("Exception:{}:{}\n Parameters:{} Exception Message:{}\n",
                    signature.getDeclaringTypeName(),signature.getName(),
                    Arrays.toString(joinPoint.getArgs()),
                    e.getMessage(),
                    e);
        }
    }
}
