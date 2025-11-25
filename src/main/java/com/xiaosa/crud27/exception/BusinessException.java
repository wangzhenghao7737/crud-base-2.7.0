package com.xiaosa.crud27.exception;

import com.xiaosa.crud27.common.BaseCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException{
    private final BaseCode baseCode;
    public BusinessException(BaseCode baseCode){
        super(baseCode.toString());
        this.baseCode = baseCode;
    }
}
