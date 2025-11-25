package com.xiaosa.crud27.exception;

import com.xiaosa.crud27.common.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
@Component
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> handleBusinessException(BusinessException e) {
        return BaseResponse.error(e.getBaseCode());
    }
    @ExceptionHandler(SystemException.class)
    public BaseResponse<?> handleSystemException(SystemException e) {
        return BaseResponse.error(e.getBaseCode());
    }
    @ExceptionHandler(Exception.class)
    public BaseResponse<?> handleException(Exception e) {
        return BaseResponse.error();
    }
}
