package com.xiaosa.crud27.exception;

import com.xiaosa.crud27.common.BaseCode;
import lombok.Getter;

@Getter
public class SystemException extends RuntimeException{
    private final BaseCode baseCode;
    public SystemException(BaseCode baseCode,Throwable e){
        super(e);
        this.baseCode = baseCode;
    }
}
