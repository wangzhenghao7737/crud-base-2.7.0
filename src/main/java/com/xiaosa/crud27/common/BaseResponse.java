package com.xiaosa.crud27.common;

import lombok.Getter;

@Getter
public class BaseResponse<T> {
    private int code;
    private String message;
    private T data;
    public BaseResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    public static <T> BaseResponse<T> success(){
        return new BaseResponse<>(BaseCode.SUCCESS.getCode(), BaseCode.SUCCESS.getMessage(),null);
    }
    public static <T> BaseResponse<T> success(T data){
        return new BaseResponse<>(BaseCode.SUCCESS.getCode(), BaseCode.SUCCESS.getMessage(), data);
    }
    public static <T> BaseResponse<T> success(BaseCode baseCode, T data){
        return new BaseResponse<>(baseCode.getCode(), baseCode.getMessage(), data);
    }
    public static <T> BaseResponse<T> error(){
        return new BaseResponse<>(BaseCode.SYSTEM_ERROR.getCode(),BaseCode.SYSTEM_BUSY.getMessage(),null);
    }
    public static <T> BaseResponse<T> error(BaseCode baseCode){
        return new BaseResponse<>(baseCode.getCode(), baseCode.getMessage(),null);
    }
}
