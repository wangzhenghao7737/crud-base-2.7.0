package com.xiaosa.crud27.aop;

import com.xiaosa.crud27.annotation.RequestLogging;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class ControllerRequestLogging {

    @Pointcut("@annotation(com.xiaosa.crud27.annotation.RequestLogging)")
    public void pointcut() {
    }
    @Before("@annotation(requestLogging)")
    public void before(JoinPoint joinPoint, RequestLogging requestLogging) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        if (requestLogging != null && requestLogging.log()) {
            log.info("Request: {}:{} Parameters:{}", signature.getDeclaringTypeName(),
                    signature.getName(),
                    Arrays.toString(joinPoint.getArgs()));
        }
    }
}
