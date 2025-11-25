package com.xiaosa.crud27.common;

import lombok.Getter;

@Getter
public enum BaseCode {
    SUCCESS(0,"success","success"),
    /**
     * 用户相关
     */
    USER_NOT_LOGIN(1001,"user unlogin","user unlogin"),
    USER_NOT_EXIST(1002,"user not exist","user not exist"),
    USER_PASSWORD_ERROR(1003,"user password error","user password error"),
    USER_LOGIN_SUCCESS(1004,"user login success","success"),
    USER_BALANCE_NOT_ENOUGH(1005,"user balance not enough","user balance not enough"),
    /**
     * 秒杀相关
     */
    SECKILL_SUCCESS(2001,"seckill success","success"),
    SECKILL_FAILED(2002,"seckill failed","failed"),
    SECKILL_NOT_FIND(2003,"seckill not find","seckill not start"),
    /**
     * 商品相关
     */
    PRODUCT_NOT_FOUND(2004,"product not found","product not found"),
    PRODUCT_NOT_ENOUGH(2005,"product not enough","product not enough"),
    PRODUCT_SALE_OUT(2006,"product sale out","product sale out"),
    PRODUCT_STOP_SALE(2007,"product stop sale","product stop sale"),
    PRODUCT_NOT_EXIST(2008,"product not exist","product not exist"),
    /**
     * 系统相关
     */
    SYSTEM_BUSY(5001,"system busy","error"),
    DYNAMIC_DATA_SOURCE_ERROR(5002,"dynamic data source error","dynamic data source error"),
    DYNAMIC_TRANSACTION_ERROR(5003,"dynamic transaction error","dynamic transaction error"),
    SYSTEM_BLOOMFILTER_WARMUP_ERROR(5004,"system bloomfilter warmup error","system bloomfilter warmup error"),
    SYSTEM_ERROR(5000,"system error","error");

    private final int code;
    private final String message;
    private final String description;
    BaseCode(int code, String message, String description) {
        this.code = code;
        this.message = message;
        this.description = description;
    }

    @Override
    public String toString() {
        return code + ":" + message + ":" + description;
    }
}
